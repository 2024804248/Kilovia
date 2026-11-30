package com.example.kilovia;

import android.os.Bundle;
import android.content.Intent;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Locale;

public class BillsActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private ListView list;
    private TextView empty;
    private final ArrayList<BillRow> bills = new ArrayList<>();
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_bills);wireBottomNavigation();
        db = new DatabaseHelper(this);
        list = findViewById(R.id.billsListView); empty = findViewById(R.id.emptyText);
        list.setEmptyView(empty);
        findViewById(R.id.billsBack).setOnClickListener(v -> finish());
        load();
    }
    @Override protected void onResume(){super.onResume(); if(db!=null) load();}
    private void load(){
        bills.clear(); Cursor c=db.getAllBills();
        while(c.moveToNext()) bills.add(new BillRow(c.getInt(0), monthOnly(c.getString(1)), c.getDouble(2)));
        c.close(); list.setAdapter(new BillAdapter());
        list.setOnItemClickListener((p,v,pos,id)->{Intent i=new Intent(this,BillDetailActivity.class);i.putExtra("billId",bills.get(pos).id);startActivity(i);});
    }
    private String monthOnly(String value){ if(value==null)return ""; String[] months={"January","February","March","April","May","June","July","August","September","October","November","December"}; for(String m:months)if(value.startsWith(m))return m; return value; }
    private static class BillRow { int id; String month; double cost; BillRow(int i,String m,double c){id=i;month=m;cost=c;} }
    private class BillAdapter extends BaseAdapter {
        @Override public int getCount(){return bills.size();}
        @Override public Object getItem(int p){return bills.get(p);}
        @Override public long getItemId(int p){return bills.get(p).id;}
        @Override public View getView(int position,View convert,ViewGroup parent){
            View row=convert; if(row==null)row=LayoutInflater.from(BillsActivity.this).inflate(R.layout.bill_history_item,parent,false);
            BillRow b=bills.get(position);
            ((TextView)row.findViewById(R.id.historyMonth)).setText(b.month);
            ((TextView)row.findViewById(R.id.historyFinalCost)).setText(String.format(Locale.getDefault(),"Final cost: RM %.2f",b.cost));
            return row;
        }
    }

 private void wireBottomNavigation(){
  View calc=findViewById(R.id.navCalculate), bills=findViewById(R.id.navBills), about=findViewById(R.id.navAbout);
  if(calc!=null) calc.setOnClickListener(v->{Intent i=new Intent(this,MainActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(bills!=null) bills.setOnClickListener(v->{Intent i=new Intent(this,BillsActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(about!=null) about.setOnClickListener(v->{Intent i=new Intent(this,AboutActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
 }

}
