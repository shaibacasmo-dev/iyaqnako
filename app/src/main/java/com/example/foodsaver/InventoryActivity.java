package com.example.foodsaver;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class InventoryActivity extends AppCompatActivity {

    RecyclerView recyclerInventory;
    ArrayList<Item> itemList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.inventory); // Use your RecyclerView layout

        // --- RecyclerView Setup ---
        recyclerInventory = findViewById(R.id.recyclerInventory);
        recyclerInventory.setLayoutManager(new LinearLayoutManager(this));
        loadInventory();

        // --- BottomNavigationView Setup ---
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_inventory);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(InventoryActivity.this, HomeActivity.class));
                return true;
            } else if (itemId == R.id.nav_inventory) {
                // Already on inventory screen
                return true;
            } else if (itemId == R.id.nav_notification) {
                startActivity(new Intent(InventoryActivity.this, NotificationActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(InventoryActivity.this, ProfileActivity.class));
                return true;
            }
            return false;
        });

        // --- FloatingActionButton Setup ---
        FloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(view -> startActivity(new Intent(InventoryActivity.this, AddItemActivity.class)));
    }

    private void loadInventory() {
        String url = "http://10.0.2.2/api/get_items.php?user_id=1";

        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray array = new JSONArray(response);
                        itemList.clear();

                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);

                            Item item = new Item();
                            item.name = obj.getString("name");
                            item.food_type = obj.getString("food_type");
                            item.expiry_date = obj.getString("expiry_date");

                            itemList.add(item);
                        }

                        ItemAdapter adapter = new ItemAdapter(this, itemList);
                        recyclerInventory.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error parsing inventory data", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error loading inventory!!!!!!", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
