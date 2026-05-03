package com.mika.expensetracker.utility;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.mika.expensetracker.R;
import com.mika.expensetracker.model.Transaction;

public class AddTransactionDialog extends DialogFragment {
    public interface DialogListener {
        void onConfirm(Transaction transaction);
        void onCancel();
    }

    private DialogListener listener;
    private String title;
    private String message;

    // Factory method — hindari langsung pakai constructor
    public static AddTransactionDialog newInstance(String title) {
        AddTransactionDialog dialog = new AddTransactionDialog();
        Bundle args = new Bundle();
        args.putString("title", title);
        dialog.setArguments(args);
        return dialog;
    }

    public void setDialogListener(DialogListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            title = getArguments().getString("title");
        }

        View view = LayoutInflater.from(getContext()).inflate(R.layout.add_transaction_dialog, null);

        view.<TextView>findViewById(R.id.tv_title).setText(title);

        view.findViewById(R.id.btn_revenue).setOnClickListener(v -> {
            EditText inName = view.findViewById(R.id.input_transaction_name);
            EditText inAmount = view.findViewById(R.id.input_transaction_amount);

            String name = inName.getText().toString().trim();
            String rawAmount = inAmount.getText().toString().trim();

            if (name.isEmpty()) {
                showWarning(inName, "Name can't be empty!");
                return;
            }

            if (rawAmount.isEmpty()) {
                showWarning(inAmount, "Amount can't be empty!");
                return;
            }
            int amount = Integer.parseInt(rawAmount);
            if (amount == 0) {
                showWarning(inAmount, "Amount can't be zero!");
                return;
            }


            if (listener != null) listener.onConfirm(Transaction.revenue(name, amount));
            dismiss();
        });

        view.findViewById(R.id.btn_expenses).setOnClickListener(v -> {
            EditText inName = view.findViewById(R.id.input_transaction_name);
            EditText inAmount = view.findViewById(R.id.input_transaction_amount);

            String name = inName.getText().toString().trim();
            String rawAmount = inAmount.getText().toString().trim();

            if (name.isEmpty()) {
                showWarning(inName, "Name can't be empty!");
                return;
            }

            if (rawAmount.isEmpty()) {
                showWarning(inAmount, "Amount can't be empty!");
                return;
            }
            int amount = Integer.parseInt(rawAmount);
            if (amount == 0) {
                showWarning(inAmount, "Amount can't be zero!");
                return;
            }

            if (listener != null) listener.onConfirm(Transaction.expenses(name, amount));
            dismiss();
        });

        view.findViewById(R.id.btn_cancel).setOnClickListener(v -> {
            if (listener != null) listener.onCancel();
            dismiss();
        });

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setView(view);

        AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null){
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        return dialog;
    }

    private void showWarning(EditText field, String message) {
        field.setError(message);
        field.requestFocus();
    }
}
