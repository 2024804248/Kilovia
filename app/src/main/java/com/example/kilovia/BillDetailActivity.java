package com.example.kilovia;
import android.os.Bundle;import android.content.Intent;import android.database.Cursor;import android.view.View;import android.widget.Button;import android.widget.TextView;import android.widget.Toast;import androidx.appcompat.app.AppCompatActivity;import java.util.Locale;
public class BillDetailActivity extends AppCompatActivity {
 private DatabaseHelper db; private int id; private String month; private int usage; private double charges,rebate,finalCost;
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_bill_detail);wireBottomNavigation();db=new DatabaseHelper(this);id=getIntent().getIntExtra("billId",-1);load();findViewById(R.id.detailBack).setOnClickListener(v->finish());findViewById(R.id.detailEdit).setOnClickListener(v->{Intent i=new Intent(this,EditBillActivity.class);i.putExtra("billId",id);startActivity(i);});findViewById(R.id.detailDelete).setOnClickListener(v->new android.app.AlertDialog.Builder(this).setTitle("Delete bill?").setMessage("This record will be permanently deleted.").setNegativeButton("Cancel",null).setPositiveButton("Delete",(d,w)->{if(db.deleteBill(id)){Toast.makeText(this,"Bill deleted",Toast.LENGTH_SHORT).show();finish();}}).show());}
 @Override protected void onResume(){super.onResume();if(db!=null)load();}
 private void load(){Cursor c=db.getBill(id);if(c.moveToFirst()){month=c.getString(c.getColumnIndexOrThrow("month"));usage=c.getInt(c.getColumnIndexOrThrow("usage"));charges=c.getDouble(c.getColumnIndexOrThrow("charges"));rebate=c.getDouble(c.getColumnIndexOrThrow("rebate"));finalCost=c.getDouble(c.getColumnIndexOrThrow("finalCost"));((TextView)findViewById(R.id.detailMonth)).setText(month);((TextView)findViewById(R.id.detailUsage)).setText(usage+" kWh");((TextView)findViewById(R.id.detailCharges)).setText(String.format(Locale.getDefault(),"RM %.2f",charges));((TextView)findViewById(R.id.detailRebate)).setText(String.format(Locale.getDefault(),"RM %.2f",rebate));((TextView)findViewById(R.id.detailFinalCost)).setText(String.format(Locale.getDefault(),"RM %.2f",finalCost));}c.close();}

 private void wireBottomNavigation(){
  View calc=findViewById(R.id.navCalculate), bills=findViewById(R.id.navBills), about=findViewById(R.id.navAbout);
  if(calc!=null) calc.setOnClickListener(v->{Intent i=new Intent(this,MainActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(bills!=null) bills.setOnClickListener(v->{Intent i=new Intent(this,BillsActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(about!=null) about.setOnClickListener(v->{Intent i=new Intent(this,AboutActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
 }

}
