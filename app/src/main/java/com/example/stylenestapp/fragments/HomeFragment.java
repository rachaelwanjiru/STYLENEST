package com.example.stylenestapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.stylenestapp.R;
import com.example.stylenestapp.adapters.ProductAdapter;
import com.example.stylenestapp.models.Product;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.featured_recycler);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        List<Product> products = new ArrayList<>();
        products.add(new Product("Urban Black T-Shirt", "KSh 1,500", "Shirts", R.drawable.ic_tshirt, "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?q=80&w=500&auto=format&fit=crop"));
        products.add(new Product("Gold Accent Trousers", "KSh 3,200", "Trousers", R.drawable.ic_tshirt, "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?q=80&w=500&auto=format&fit=crop"));
        products.add(new Product("Minimalist Sneakers", "KSh 4,500", "Shoes", R.drawable.ic_shoes, "https://images.unsplash.com/photo-1560769629-975ec94e6a86?q=80&w=500&auto=format&fit=crop"));
        products.add(new Product("Nairobi Street Hoodie", "KSh 2,800", "Accessories", R.drawable.ic_accessories, "https://images.unsplash.com/photo-1578587018452-892bacefd3f2?q=80&w=500&auto=format&fit=crop"));

        ProductAdapter adapter = new ProductAdapter(products);
        recyclerView.setAdapter(adapter);

        return view;
    }
}