package com.example.stylenestapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        String productName = getIntent().getStringExtra("product_name");
        String productPrice = getIntent().getStringExtra("product_price");
        String imageUrl = getIntent().getStringExtra("product_image_url");
        int imageRes = getIntent().getIntExtra("product_image_res", 0);

        TextView nameTv = findViewById(R.id.detail_name);
        TextView priceTv = findViewById(R.id.detail_price);
        ImageView imageIv = findViewById(R.id.detail_image);

        if (productName != null) nameTv.setText(productName);
        if (productPrice != null) priceTv.setText(productPrice);

        if (imageUrl != null && !imageUrl.isEmpty()) {
            Glide.with(this)
                    .load(imageUrl)
                    .placeholder(R.drawable.ic_tshirt)
                    .into(imageIv);
        } else if (imageRes != 0) {
            imageIv.setImageResource(imageRes);
        }
    }
}