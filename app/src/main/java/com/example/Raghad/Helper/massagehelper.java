package com.example.Raghad.Helper;

import android.content.Context;
import android.widget.Toast;

public class massagehelper {
    public static Toast MakeMassage(Context ctx,String message){
        return  Toast.makeText(ctx,message,Toast.LENGTH_LONG);
    }
}
