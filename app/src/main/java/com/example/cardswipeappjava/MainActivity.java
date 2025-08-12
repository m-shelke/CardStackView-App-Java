package com.example.cardswipeappjava;

import android.os.Bundle;
import android.view.animation.AccelerateInterpolator;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.cardswipeappjava.databinding.ActivityMainBinding;
import com.yuyakaido.android.cardstackview.CardStackLayoutManager;
import com.yuyakaido.android.cardstackview.CardStackView;
import com.yuyakaido.android.cardstackview.Direction;
import com.yuyakaido.android.cardstackview.Duration;
import com.yuyakaido.android.cardstackview.StackFrom;
import com.yuyakaido.android.cardstackview.SwipeAnimationSetting;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    List<Card> cardList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cardList.add(new Card("Hello",ResourcesCompat.getDrawable(getResources(),R.drawable.ic_launcher_background,null)));
        cardList.add(new Card("Hello",ResourcesCompat.getDrawable(getResources(),R.drawable.ic_launcher_background,null)));
        cardList.add(new Card("Hello",ResourcesCompat.getDrawable(getResources(),R.drawable.ic_launcher_background,null)));
        cardList.add(new Card("Hello",ResourcesCompat.getDrawable(getResources(),R.drawable.ic_launcher_background,null)));
        cardList.add(new Card("Hello",ResourcesCompat.getDrawable(getResources(),R.drawable.ic_launcher_background,null)));


        CardAdapter cardAdapter = new CardAdapter(cardList);
        binding.cardStackView.setLayoutManager(new CardStackLayoutManager(this));
        binding.cardStackView.setAdapter(cardAdapter);

        SwipeAnimationSetting setting = new SwipeAnimationSetting.Builder()
                .setDirection(Direction.Right)
                .setDuration(Duration.Normal.duration)
                .setInterpolator(new AccelerateInterpolator())
                .build();

        CardStackLayoutManager cardStackLayoutManager = new CardStackLayoutManager(this);

        cardStackLayoutManager.setSwipeAnimationSetting(setting);
        binding.cardStackView.swipe();

        SwipeAnimationSetting setting1 = new SwipeAnimationSetting.Builder()
                .setDirection(Direction.Right)
                .setDuration(Duration.Normal.duration)  // Duration.Normal.duration in Kotlin
                .setInterpolator(new AccelerateInterpolator())
                .build();

        cardStackLayoutManager.setSwipeAnimationSetting(setting1);
        binding.cardStackView.rewind();

        cardStackLayoutManager.setTranslationInterval(8.0f);
        cardStackLayoutManager.setStackFrom(StackFrom.None);
        cardStackLayoutManager.setVisibleCount(3);
        cardStackLayoutManager.setScaleInterval(0.95f);
        cardStackLayoutManager.setMaxDegree(20.0f);
        cardStackLayoutManager.setDirections(Direction.HORIZONTAL);
        cardStackLayoutManager.setSwipeThreshold(0.3f);



    }
}