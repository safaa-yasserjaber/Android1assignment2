package com.example.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.androidversions.R;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidAdapter extends RecyclerView.Adapter<AndroidAdapter.ViewHolder> {

    Context context;
    List<AndroidVersion> versionList;

    public AndroidAdapter(Context context, List<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_android, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        AndroidVersion version = versionList.get(position);

        holder.imgLogo.setImageResource(version.getImageResId());
        holder.txtCodeName.setText(version.getCodeName());
        holder.txtVersion.setText(version.getVersion());

        holder.txtCodeName.setTextColor(0xFFFFFFFF);
        holder.txtVersion.setTextColor(0xFFDDDDDD);

        if (position % 2 == 0) {
            holder.itemView.setBackgroundColor(0xCC1A1A2E); // كحلي غامق مع شفافية
        } else {
            holder.itemView.setBackgroundColor(0xCC24243A); // أفتح شوي + شفافية
        }
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context,
                    "You selected: " + version.getCodeName()
                            + " (" + version.getVersion() + ")",
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgLogo;
        TextView txtCodeName, txtVersion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgLogo = itemView.findViewById(R.id.imgLogo);
            txtCodeName = itemView.findViewById(R.id.txtCodeName);
            txtVersion = itemView.findViewById(R.id.txtVersion);
        }
    }
}