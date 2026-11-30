package com.example.kilovia;
import android.os.Bundle;import android.content.Intent;import android.net.Uri;import androidx.appcompat.app.AppCompatActivity;
public class AboutActivity extends AppCompatActivity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_about);wireBottomNavigation();findViewById(R.id.aboutBack).setOnClickListener(v->finish());findViewById(R.id.aboutWebsite).setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://github.com/"));startActivity(i);});}

 private void wireBottomNavigation(){
  android.view.View calc=findViewById(R.id.navCalculate), bills=findViewById(R.id.navBills), about=findViewById(R.id.navAbout);
  if(calc!=null) calc.setOnClickListener(v->{Intent i=new Intent(this,MainActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(bills!=null) bills.setOnClickListener(v->{Intent i=new Intent(this,BillsActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
  if(about!=null) about.setOnClickListener(v->{Intent i=new Intent(this,AboutActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); startActivity(i);});
 }

}
