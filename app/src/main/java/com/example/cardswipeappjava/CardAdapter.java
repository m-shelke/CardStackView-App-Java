package com.example.cardswipeappjava;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardswipeappjava.databinding.CardItemBinding;

import java.util.ArrayList;
import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.CardViewHolder> {

    List<Card> cardList = new ArrayList<>();

    public CardAdapter(List<Card> cardList) {
        this.cardList = cardList;
    }

    @NonNull
    @Override
    public CardAdapter.CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = (LayoutInflater) parent.getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        CardItemBinding cardItemBinding = CardItemBinding.inflate(layoutInflater);
        return new CardViewHolder(cardItemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull CardAdapter.CardViewHolder holder, int position) {
        Card card = cardList.get(position);

        holder.binding.itemText.setText(card.getContent());
        holder.binding.itemImg.setImageDrawable(card.getImage());
    }

    @Override
    public int getItemCount() {
        return cardList.size();
    }

    public static class CardViewHolder extends RecyclerView.ViewHolder {

        CardItemBinding binding;

        public CardViewHolder(@NonNull CardItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
