package com.example.fooddelivery.myproject.Helper;

import android.content.Context;
import android.widget.Toast;

import com.example.fooddelivery.myproject.Domain.FoodDomain;
import com.example.fooddelivery.myproject.Interface.ChangeNumberItemsListener;

import java.util.ArrayList;

public class ManagementCart {
    private Context context;
    private TinyDB tinyDB;
    private ArrayList<FoodDomain> getListCart;

    public ManagementCart(Context context) {
        this.context = context;
        this.tinyDB =  new TinyDB(context);
    }
    public void insertFood(FoodDomain item){
        ArrayList<FoodDomain> listFood=getListCart();
        boolean existAlready=false;
        int n=0;
        for (int i = 0; i < listFood.size(); i++) {
            if (listFood.get(i).getTitle().equals(item.getTitle())) {
                existAlready = true;
                n = i;
                break;
            }
            if (existAlready) {
                listFood.get(n).setNumberInCart(item.getNumberInCart());
            } else {
                listFood.add(item);
            }
            tinyDB.putListObject("Cardlist",listFood);
            Toast.makeText(context, "Added to your Cart", Toast.LENGTH_SHORT).show();
        }


    }
    public ArrayList<FoodDomain> getListCart() {
        return tinyDB.getListObject("Cardlist");
    }
    public void minusNumberFood(ArrayList<FoodDomain> listfood, int position, ChangeNumberItemsListener changeNumberItemsListener){
        if (listfood.get(position).getNumberInCart()==1) {
            listfood.remove(position);
        }else{
            listfood.get(position).setNumberInCart(listfood.get(position).getNumberInCart()-1);
        }
        tinyDB.putListObject("Cardlist",listfood);
        changeNumberItemsListener.changed();
    }
    public void plusNumberFood(ArrayList<FoodDomain> listFood,int position, ChangeNumberItemsListener changeNumberItemsListener){
        listFood.get(position).setNumberInCart(listFood.get(position).getNumberInCart()+1);
        tinyDB.putListObject("Cardlist",listFood);
        changeNumberItemsListener.changed();
    }
    public double gettotalfee(){
        ArrayList<FoodDomain>listfood2=getListCart();
        double fee=0;
        for (int i = 0; i < listfood2.size() ; i++) {
            fee=fee+(listfood2.get(i).getFee()*listfood2.get(i).getNumberInCart());
        }
        return fee;
    }
}
