package com.visitor.grocery;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class GroceryAdapter extends BaseAdapter {

    private final Context context;
    private final List<GroceryItem> groceryList;

    public GroceryAdapter(Context context, List<GroceryItem> groceryList) {
        this.context = context;
        this.groceryList = groceryList;
    }

    @Override
    public int getCount() {
        return groceryList.size();
    }

    @Override
    public Object getItem(int position) {
        return groceryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        // Create a new row if needed
        if (convertView == null) {

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.list_of_veg, parent, false);

            holder = new ViewHolder();

            holder.tvName = convertView.findViewById(R.id.tvVegName);
            holder.tvPrice = convertView.findViewById(R.id.tvPrice);
            holder.etQuantity = convertView.findViewById(R.id.etQuantity);
            holder.imageView = convertView.findViewById(R.id.imageView);

            convertView.setTag(holder);

        } else {

            holder = (ViewHolder) convertView.getTag();
        }

        // Get current grocery item
        GroceryItem item = groceryList.get(position);

        // Display grocery name
        holder.tvName.setText(item.getName());

        // Display price
        holder.tvPrice.setText("₹" + item.getPricePerKg() + "/kg");

        // Display image
        holder.imageView.setImageResource(item.getImageResId());

        // Remove old TextWatcher
        if (holder.textWatcher != null) {
            holder.etQuantity.removeTextChangedListener(holder.textWatcher);
        }

        // Display existing quantity
        if (item.getQuantity() > 0) {
            holder.etQuantity.setText(String.valueOf(item.getQuantity()));
        } else {
            holder.etQuantity.setText("");
        }

        // Create new TextWatcher
        holder.textWatcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                String text = s.toString().trim();

                if (text.isEmpty()) {
                    item.setQuantity(0);
                    return;
                }

                try {
                    double quantity = Double.parseDouble(text);
                    item.setQuantity(quantity);

                } catch (NumberFormatException e) {
                    item.setQuantity(0);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        // Add TextWatcher
        holder.etQuantity.addTextChangedListener(holder.textWatcher);

        return convertView;
    }

    // ViewHolder class
    private static class ViewHolder {

        TextView tvName;
        TextView tvPrice;
        EditText etQuantity;
        ImageView imageView;
        TextWatcher textWatcher;
    }
}