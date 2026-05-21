
package com.example.fooddelivery.myproject.Activity;

        import android.annotation.SuppressLint;
        import android.os.Bundle;
        import android.widget.ImageView;
        import android.widget.TextView;
        import androidx.appcompat.app.AppCompatActivity;
        import com.bumptech.glide.Glide;
        import com.example.fooddelivery.R;
        import com.example.fooddelivery.myproject.Domain.FoodDomain;
        import com.example.fooddelivery.myproject.Helper.ManagementCart;

public class ShowDetailActivity extends AppCompatActivity {
    private TextView addToCartBtn;
    private TextView titleTxt,feeTxt,descriptionTxt,numberOrderTxt, totalPriceTxt,starTxt,caloryTxt,timeTxt;
    private ImageView plusBtn, minusBtn, picFood;
    private FoodDomain object;
    private int numberOrder = 0;
    private ManagementCart managementCart;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_detail);

        managementCart =new ManagementCart(this);
        iniView();
        getBundle();
    }

    @SuppressLint("SetTextI18n")
    public void getBundle() {
        object = (FoodDomain) getIntent().getSerializableExtra("object");

        @SuppressLint("DiscouragedApi") int drawableResourceId = this.getResources()
                .getIdentifier(object.getPic(),
                        "drawable", this.getPackageName());
        Glide.with(this)
                .load(drawableResourceId)
                .into(picFood);

        titleTxt.setText(object.getTitle());
        feeTxt.setText("$" + object.getFee());
        descriptionTxt.setText(object.getDescription());
        numberOrderTxt.setText(String.valueOf(numberOrder));
        caloryTxt.setText(object.getCalories() + "calories");
        starTxt.setText(object.getStar() + "");
        timeTxt.setText(object.getTime() + "minutes");
        totalPriceTxt.setText(String.valueOf(numberOrder * object.getFee()));

        plusBtn.setOnClickListener(v -> {
            numberOrder = numberOrder + 1;
            numberOrderTxt.setText(String.valueOf(numberOrder));
            totalPriceTxt.setText(String.valueOf(numberOrder * object.getFee()));
        });
        minusBtn.setOnClickListener(v -> {
            if (numberOrder>1){
                numberOrder = numberOrder - 1;
            }
            numberOrderTxt.setText(String.valueOf(numberOrder));
            totalPriceTxt.setText(String.valueOf(numberOrder * object.getFee()));
        });
        addToCartBtn.setOnClickListener(v -> {
            object.setNumberInCart(numberOrder);
            managementCart.insertFood(object);
        });
    }
    private void iniView() {
        addToCartBtn=findViewById(R.id.addToCartBtn);
        titleTxt=findViewById(R.id.titleTxt2);
        feeTxt=findViewById(R.id.priceTxt);
        descriptionTxt=findViewById(R.id.descriptionTxt);
        numberOrderTxt=findViewById(R.id.numberOrdertext);
        plusBtn=findViewById(R.id.plusCardBtn);
        minusBtn=findViewById(R.id.minusCardBtn);
        picFood=findViewById(R.id.foodPic);
        totalPriceTxt=findViewById(R.id.totalPriceTxt);
        starTxt=findViewById(R.id.starTxt);
        caloryTxt=findViewById(R.id.textVicaloriesTxt);
        timeTxt=findViewById(R.id.timeTxt);
    }
}