package com.yscoco.kanha.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.SystemUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class VolumeChangeManager {
    private static final String EXTRA_VOLUME_STREAM_TYPE = "android.media.EXTRA_VOLUME_STREAM_TYPE";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private final AudioManager mAudioManager;
    private final Context mContext;
    private boolean mRegistered = false;
    private VolumeBroadcastReceiver mVolumeBroadcastReceiver;
    private VolumeChangeListener mVolumeChangeListener;

    public static class VolumeBroadcastReceiver extends BroadcastReceiver {
        private final WeakReference<VolumeChangeManager> mObserverWeakReference;

        public VolumeBroadcastReceiver(VolumeChangeManager volumeChangeManager) {
            this.mObserverWeakReference = new WeakReference<>(volumeChangeManager);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VolumeChangeManager volumeChangeManager;
            VolumeChangeListener volumeChangeListener;
            int currentMusicVolume;
            if (!VolumeChangeManager.VOLUME_CHANGED_ACTION.equals(intent.getAction()) || intent.getIntExtra(VolumeChangeManager.EXTRA_VOLUME_STREAM_TYPE, -1) != 3 || (volumeChangeManager = this.mObserverWeakReference.get()) == null || (volumeChangeListener = volumeChangeManager.getVolumeChangeListener()) == null || (currentMusicVolume = volumeChangeManager.getCurrentMusicVolume()) < 0) {
                return;
            }
            volumeChangeListener.onSystemVolumeChanged(currentMusicVolume);
        }
    }

    public interface VolumeChangeListener {
        void onSystemVolumeChanged(int i3);
    }

    public VolumeChangeManager(Context context) {
        this.mContext = context;
        this.mAudioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public void adjustVolume(int i3, int i6) {
        if (this.mAudioManager == null) {
            return;
        }
        if (getCurrentMusicVolume() == getMaxMusicVolume()) {
            i6 = 1;
        }
        this.mAudioManager.adjustStreamVolume(3, i3, i6);
    }

    public int getCurrentMusicVolume() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    public int getMaxMusicVolume() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 15;
    }

    public VolumeChangeListener getVolumeChangeListener() {
        return this.mVolumeChangeListener;
    }

    public int getVolumePercent() {
        return (getCurrentMusicVolume() * 100) / getMaxMusicVolume();
    }

    public boolean isMusicActive() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null) {
            return false;
        }
        return audioManager.isMusicActive();
    }

    public void registerReceiver() {
        this.mVolumeBroadcastReceiver = new VolumeBroadcastReceiver(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(VOLUME_CHANGED_ACTION);
        this.mContext.registerReceiver(this.mVolumeBroadcastReceiver, intentFilter);
        this.mRegistered = true;
    }

    public void setVolume(int i3) {
        if (this.mAudioManager != null && i3 >= 0 && i3 <= getMaxMusicVolume()) {
            this.mAudioManager.setStreamVolume(3, i3, 1);
        }
    }

    public void setVolumeChangeListener(VolumeChangeListener volumeChangeListener) {
        this.mVolumeChangeListener = volumeChangeListener;
    }

    public void setVolumePercent(int i3) {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null) {
            return;
        }
        audioManager.setStreamVolume(3, Math.round(getMaxMusicVolume() * 0.01f * i3), 0);
        LogUtil.info(SystemUtil.TAG, (getMaxMusicVolume() * 0.01f) + "");
    }

    public void unregisterReceiver() {
        if (this.mRegistered) {
            try {
                this.mContext.unregisterReceiver(this.mVolumeBroadcastReceiver);
                this.mVolumeChangeListener = null;
                this.mRegistered = false;
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }
}
