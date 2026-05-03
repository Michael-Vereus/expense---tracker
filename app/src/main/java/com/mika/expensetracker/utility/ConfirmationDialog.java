package com.mika.expensetracker.utility;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.mika.expensetracker.R;

public class ConfirmationDialog extends DialogFragment {

    public interface DialogListener {
        void onConfirm();

        void onCancel();
    }


    private ConfirmationDialog.DialogListener listener;
    private String title;
    private String message;

    private TextView dialogTitle;

    public static ConfirmationDialog newInstance(String title) {
        ConfirmationDialog dialog = new ConfirmationDialog();
        Bundle args = new Bundle();
        args.putString("title", title);
        dialog.setArguments(args);
        return dialog;
    }
    public void setDialogListener(ConfirmationDialog.DialogListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            title = getArguments().getString("title");
        }
        View view = LayoutInflater.from(getContext()).inflate(R.layout.confirmation_dialog, null);

        dialogTitle = view.findViewById(R.id.tv_title);
        dialogTitle.setText(title);

        view.findViewById(R.id.btn_cancel).setOnClickListener(v -> {
            listener.onCancel();
            dismiss();
        });

        view.findViewById(R.id.btn_confirm).setOnClickListener(v -> {
            listener.onConfirm();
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
}
