package com.example.myapplication;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    Context context;
    List<Item> videoList;

    public VideoAdapter(Context context, List<Item> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        Item video = videoList.get(position);

        holder.title.setText(video.getSnippet().getTitle());
        holder.desc.setText(video.getSnippet().getDescription());
        holder.channel.setText(video.getSnippet().getChannelTitle());
        holder.date.setText(video.getSnippet().getPublishedAt());

        Glide.with(context)
                .load(video.getSnippet().getThumbnails().getMedium().getUrl())
                .into(holder.thumbnail);
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc, channel, date;
        ImageView thumbnail;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.videoTitle);
            desc = itemView.findViewById(R.id.videoDesc);
            channel = itemView.findViewById(R.id.channelTitle);
            date = itemView.findViewById(R.id.publishDate);
            thumbnail = itemView.findViewById(R.id.thumbnail);
        }
    }
}

