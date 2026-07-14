package com.example.stylenestapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.stylenestapp.CheckoutActivity;
import com.example.stylenestapp.R;
import com.example.stylenestapp.adapters.ProductAdapter;
import com.example.stylenestapp.models.Product;
import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.cart_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Product> cartProducts = new ArrayList<>();
        cartProducts.add(new Product("Urban Black T-Shirt", "KSh 1,500", "Shirts", R.drawable.ic_tshirt, "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?q=80&w=500&auto=format&fit=crop"));
        cartProducts.add(new Product("Minimalist Sneakers", "KSh 4,500", "Shoes", R.drawable.ic_shoes, "https://images.unsplash.com/photo-1560769629-975ec94e6a86?q=80&w=500&auto=format&fit=crop"));

        ProductAdapter adapter = new ProductAdapter(cartProducts);
        recyclerView.setAdapter(adapter);

        TextView totalTv = view.findViewById(R.id.cart_total);
        totalTv.setText("KSh 6,000");

        view.findViewById(R.id.checkout_button).setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), CheckoutActivity.class));
        });

        return view;
    }
}