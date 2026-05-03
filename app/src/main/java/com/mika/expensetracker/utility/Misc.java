package com.mika.expensetracker.utility;

import android.content.Context;
import android.widget.Toast;

public class Misc {
    public static void alertUser(String string, Context context){
        Toast.makeText(context, string, Toast.LENGTH_SHORT).show();
    }
}
