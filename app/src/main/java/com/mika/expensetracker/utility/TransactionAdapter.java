package com.mika.expensetracker.utility;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.mika.expensetracker.R;
import com.mika.expensetracker.contract.OnTransactionListener;
import com.mika.expensetracker.model.Transaction;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends BaseAdapter {

    private Context context;
    private OnTransactionListener onTransactionListener;
    private List<Transaction> transactionList;

    LayoutInflater layoutInflater;


    public TransactionAdapter(Context context, List<Transaction> transactionList, OnTransactionListener onTransactionListener){
        this.context = context;
        this.transactionList = transactionList;
        this.layoutInflater = (LayoutInflater.from(context));
        this.onTransactionListener = onTransactionListener;
    }
    @Override
    public int getCount() {
        return transactionList.size();
    }

    @Override
    public Object getItem(int position) {
        return transactionList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = layoutInflater.inflate(R.layout.transaction_list_view, parent, false);
        }
        Button delete = (Button) convertView.findViewById(R.id.deleteTransaction);
        TextView transaction = (TextView) convertView.findViewById(R.id.transaction);
        TextView amount = (TextView) convertView.findViewById(R.id.list_amount);
        TextView type = (TextView) convertView.findViewById(R.id.list_type);

        Transaction transactionRaw = transactionList.get(position);
        NumberFormat formatter = NumberFormat.getInstance(new Locale("id", "ID"));
        String formatted = "Rp " + formatter.format(transactionRaw.getAmount());
        transaction.setText(transactionRaw.getTransaction_name());
        amount.setText(formatted);
        type.setText(transactionRaw.getTransactionType().toString().substring(0,3));

        delete.setOnClickListener(v -> {
            onTransactionListener.OnDeleteClick(transactionRaw.getTransaction_id());
            notifyDataSetChanged();
        });
        return convertView;
    }

    public void clear() {
        transactionList.clear();
    }

    public void addAll(List<Transaction> newList) {
        transactionList.addAll(newList);
    }
}
