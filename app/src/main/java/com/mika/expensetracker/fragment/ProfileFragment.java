package com.mika.expensetracker.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.mika.expensetracker.R;
import com.mika.expensetracker.controller.TransactionController;
import com.mika.expensetracker.controller.UserController;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.TransactionType;
import com.mika.expensetracker.utility.ConfirmationDialog;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProfileFragment extends Fragment {
    private TransactionController transactionController;
    private TextView tvNetBalance, tvTotalIncome, tvTotalExpenses;
    private Button deleteAllBtn ;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        transactionController = new ViewModelProvider(requireActivity())
                .get(TransactionController .class);

        UserController userController = new UserController(requireActivity());

        tvNetBalance    = view.findViewById(R.id.tvNetBalance);
        tvTotalIncome   = view.findViewById(R.id.tvTotalIncome);
        tvTotalExpenses = view.findViewById(R.id.tvTotalExpenses);
        deleteAllBtn    = view.findViewById(R.id.deleteAllData);


        transactionController.getTransactionLiveData()
                .observe(getViewLifecycleOwner(), this::updateSummary);

        deleteAllBtn.setOnClickListener(v -> {
            ConfirmationDialog confirmationDialog = ConfirmationDialog.newInstance("Are You Sure ?");

            confirmationDialog.setDialogListener(new ConfirmationDialog.DialogListener() {
                @Override
                public void onConfirm() {
                    userController.delete();
                    transactionController.deleteAllTransactions();
                }

                @Override
                public void onCancel() {

                }
            });

            confirmationDialog.show(getChildFragmentManager(), "ConfirmationDialog");
        });
    }

    private void updateSummary(List<Transaction> transactions) {
        int totalIncome   = 0;
        int totalExpenses = 0;

        for (Transaction t : transactions) {
            if (t.getTransactionType() == TransactionType.REVENUE) {
                totalIncome += t.getAmount();
            } else {
                totalExpenses += t.getAmount();
            }
        }

        int netBalance = totalIncome - totalExpenses;

        tvNetBalance.setText(formatRupiah(netBalance));
        tvTotalIncome.setText(formatRupiah(totalIncome));
        tvTotalExpenses.setText(formatRupiah(totalExpenses));
    }

    private String formatRupiah(int amount) {
        NumberFormat fmt = NumberFormat.getNumberInstance(new Locale("id", "ID"));
        return "Rp " + fmt.format(amount);
    }

}