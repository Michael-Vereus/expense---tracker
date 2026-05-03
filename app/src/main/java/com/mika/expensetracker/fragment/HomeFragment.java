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
import android.widget.ListView;

import com.mika.expensetracker.R;
import com.mika.expensetracker.contract.OnTransactionListener;
import com.mika.expensetracker.controller.TransactionController;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.utility.AddTransactionDialog;
import com.mika.expensetracker.utility.Misc;
import com.mika.expensetracker.utility.TransactionAdapter;

import java.util.ArrayList;

public class HomeFragment extends Fragment {
    private Button addTransaction;
    private ListView lot;

    private TransactionController transactionController;
    private TransactionAdapter transactionAdapter;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        addTransaction = view.findViewById(R.id.addTransaction);
        lot = view.findViewById(R.id.listOfTransactions);
        transactionController = new ViewModelProvider(requireActivity())
                .get(TransactionController.class);
        transactionController.getTransactionLiveData().observe(getViewLifecycleOwner(), transactions -> {
            transactionAdapter.notifyDataSetChanged();
        });

        transactionAdapter = new TransactionAdapter(getContext(), new ArrayList<>(), new OnTransactionListener() {
            @Override
            public void OnDeleteClick(String idToDelete) {
                Misc.alertUser(transactionController.deleteTransaction(idToDelete),requireActivity());
            }
        });
        lot.setAdapter(transactionAdapter);

        transactionController.getTransactionLiveData().observe(getViewLifecycleOwner(), transactions -> {
            transactionAdapter.clear();
            transactionAdapter.addAll(transactions);
            transactionAdapter.notifyDataSetChanged();
        });

        addTransaction.setOnClickListener(v -> {
            AddTransactionDialog dialog = AddTransactionDialog.newInstance(
                    "Add Transaction"
            );
            dialog.setDialogListener(new AddTransactionDialog.DialogListener() {
                @Override
                public void onConfirm(Transaction transaction) {
                    Misc.alertUser(transactionController.addTransaction(transaction), requireActivity());
                }

                @Override
                public void onCancel() {

                }
            });
            dialog.show(getChildFragmentManager(), "AddTransactionDialog");
        });
    }
}