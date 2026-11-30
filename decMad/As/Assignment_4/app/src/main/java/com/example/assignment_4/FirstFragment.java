package com.example.assignment_4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.assignment_4.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    private static final long LOADING_DURATION_MS = 3000L;

    private FragmentFirstBinding binding;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable loadingRunnable;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button startButton = binding.buttonStartLoading;
        ProgressBar progressBar = binding.progressBar;
        TextView statusTextView = binding.tvLoadingStatus;

        startButton.setOnClickListener(v -> startLoadingSimulation(startButton, progressBar, statusTextView));
    }

    private void startLoadingSimulation(Button startButton, ProgressBar progressBar, TextView statusTextView) {
        if (loadingRunnable != null) {
            handler.removeCallbacks(loadingRunnable);
        }

        startButton.setEnabled(false);
        progressBar.setVisibility(View.VISIBLE);
        statusTextView.setText(R.string.loading_in_progress);
        statusTextView.setVisibility(View.VISIBLE);

        loadingRunnable = () -> {
            if (binding == null) {
                return;
            }
            progressBar.setVisibility(View.GONE);
            statusTextView.setText(R.string.loading_complete);
            startButton.setEnabled(true);
        };

        handler.postDelayed(loadingRunnable, LOADING_DURATION_MS);
    }

    @Override
    public void onDestroyView() {
        if (loadingRunnable != null) {
            handler.removeCallbacks(loadingRunnable);
        }
        super.onDestroyView();
        binding = null;
    }
}
