package com.example.fooddelivery.myproject.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fooddelivery.R;
import com.example.fooddelivery.myproject.Adapter.CartListAdapter;
import com.example.fooddelivery.myproject.Helper.ManagementCart;
import com.example.fooddelivery.myproject.Interface.ChangeNumberItemsListener;

public class CartActivity extends AppCompatActivity {
    public RecyclerView.Adapter adapter;
    private RecyclerView view;
    private ManagementCart managementCart;
    private TextView totalFeeTxt,taxTxt,deliveryTxt,totalTxt,emptyTxt;
    private double tax;
    private ScrollView scrollView;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        managementCart=new ManagementCart(this);

        initView();
        initlist();
        bottomNavigation();
    }
    private void bottomNavigation() {
        LinearLayout homebtn = findViewById(R.id.homeBtn);
        LinearLayout cartBtn = findViewById(R.id.cartBtn);


        homebtn.setOnClickListener(v -> startActivity(new Intent(CartActivity.this,MainActivity.class)));
        cartBtn.setOnClickListener(v -> startActivity(new Intent(CartActivity.this,CartActivity.class)));
    }

    private void initlist() {
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false);
         view.setLayoutManager(linearLayoutManager);
         adapter=new CartListAdapter(managementCart.getListCart(), this, new ChangeNumberItemsListener() {
             @Override
             public void changed() {
                 calculatecard();
             }
         });
         view.setAdapter(adapter);
         if (managementCart.getListCart().isEmpty()){
             emptyTxt.setVisibility(View.VISIBLE);
             scrollView.setVisibility(View.GONE);
         }else {
             emptyTxt.setVisibility(View.GONE);
             scrollView.setVisibility(View.VISIBLE);

         }
    }

    @SuppressLint("SetTextI18n")
    private void calculatecard() {
        double percentTax=0.02;
        double delivery=10;
        tax=Math.round((managementCart.gettotalfee()*percentTax)*100.0)/100.0;
        double total=Math.round((managementCart.gettotalfee()+tax+delivery)*100.0)/100.0;
        double itemTotal=Math.round(managementCart.gettotalfee() * 100.0) / 100.0;

        totalFeeTxt.setText( " $ " + itemTotal);
        taxTxt.setText("$" + tax);
        deliveryTxt.setText("$"+ delivery);
        totalTxt.setText("$"+ total);

    }
    private void initView() {
        totalFeeTxt=findViewById(R.id.totalFeeTxt);
        taxTxt=findViewById(R.id.taxTxt);
        deliveryTxt=findViewById(R.id.deliveryTxt);
        totalTxt = findViewById(R.id.totalTxt);
        view=findViewById(R.id.view);
        scrollView=findViewById(R.id.scrollView);
        emptyTxt=findViewById(R.id.emptyTxt);

    }
}
