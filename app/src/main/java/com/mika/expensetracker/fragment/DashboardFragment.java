package com.mika.expensetracker.fragment;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.mika.expensetracker.R;
import com.mika.expensetracker.controller.TransactionController;
import com.mika.expensetracker.utility.DailySummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DashboardFragment extends Fragment {
    public TransactionController transactionController;

    public DashboardFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        transactionController = new ViewModelProvider(requireActivity())
                .get(TransactionController.class);
        PieChart pieChart = view.findViewById(R.id.piechart);
        BarChart barChart = view.findViewById(R.id.barchart);

        pieChart.getDescription().setEnabled(false);

        // Animate only once, on first draw
        pieChart.animateY(1000);

        // This lambda fires every time transactionLiveData emits a new value.
        // getViewLifecycleOwner() ensures the observer is cleaned up
        // when the fragment's view is destroyed — no leaks.
        transactionController.getTransactionLiveData().observe(getViewLifecycleOwner(), transactions -> {
            List<PieEntry> entries = transactionController.getStatForPieChart();

            if (entries.isEmpty()) {
                pieChart.clear();
                pieChart.setNoDataText("No transactions to display.");
                pieChart.invalidate();
                return; // bail before touching chart data
            }

            PieDataSet dataSet = new PieDataSet(entries, "Revenue vs Expenses");
            dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
            dataSet.setValueTextSize(16f);

            pieChart.setData(new PieData(dataSet));
            pieChart.setExtraOffsets(10f, 10f, 10f, 10f);
            pieChart.invalidate(); // safe to call now — data is always current
        });


        // test this later
        transactionController.getTransactionLiveData().observe(getViewLifecycleOwner(), transactionList -> {
            List<DailySummary> summaries = transactionController.getLast7DaysTotal();
            List<BarEntry> barData = new ArrayList<>();
            List<String> labels = new ArrayList<>();

            for (int i = 0; i < summaries.size(); i++) {
                barData.add(new BarEntry(i, summaries.get(i).total));
                labels.add(summaries.get(i).dayLabel);
            }

            barChart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(labels));
            barChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            barChart.getXAxis().setGranularity(1f);

            BarDataSet barDataSet = new BarDataSet(barData, "Last 7 Days");
            barDataSet.setColors(ColorTemplate.COLORFUL_COLORS); // Set bar colors
            barDataSet.setValueTextColor(Color.BLACK);           // Set text color for bar values
            barDataSet.setValueTextSize(16f);                    // Set text size

            barChart.setExtraOffsets(20f, 20f, 20f, 20f);
            barChart.setFitBars(true);                           // Make bars fit within the chart
            barChart.setData(new BarData(barDataSet));
            barChart.setDrawValueAboveBar(true);
            barChart.animateY(2000);
            barChart.zoom(3.0f, 1.0f, 0f, 0f);
            barChart.getDescription().setEnabled(false);
            barChart.moveViewToX(barData.size() - 1);

        });
    }
}