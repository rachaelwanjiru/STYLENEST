package com.example.stylenestapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.stylenestapp.R;
import com.example.stylenestapp.adapters.CategoryAdapter;
import com.example.stylenestapp.models.Category;
import java.util.ArrayList;
import java.util.List;

public class CategoriesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categories, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.categories_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Shirts", 0, "https://images.unsplash.com/photo-1620799140408-edc6dcb6d633?q=80&w=500&auto=format&fit=crop"));
        categories.add(new Category("Trousers", 0, "https://images.unsplash.com/photo-1473966968600-fa804b86862b?q=80&w=500&auto=format&fit=crop"));
        categories.add(new Category("Dresses", 0, "https://images.unsplash.com/photo-1496747611176-843222e1e57c?q=80&w=500&auto=format&fit=crop"));
        categories.add(new Category("Shoes", 0, "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?q=80&w=500&auto=format&fit=crop"));
        categories.add(new Category("Accessories", 0, "https://images.unsplash.com/photo-1511406384665-27032c8dd915?q=80&w=500&auto=format&fit=crop"));

        CategoryAdapter adapter = new CategoryAdapter(categories);
        recyclerView.setAdapter(adapter);

        return view;
    }
}