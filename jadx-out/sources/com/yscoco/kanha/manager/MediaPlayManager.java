package com.yscoco.kanha.manager;

import a3.n;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.blankj.utilcode.util.e;
import com.yscoco.lib.util.ContextUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaPlayManager {
    private static final String TAG = "MediaPlayManager";
    private AudioFocusRequest audioFocusRequest;
    private int currentMediaVolume;
    private boolean isMaxVolume;
    private boolean isPlay;
    private List<IStateListener> listeners;
    private AudioManager mAudioManager;
    private Handler mHandler;
    private final AudioManager.OnAudioFocusChangeListener mListener;
    private MediaPlayer mMediaPlayer;

    public interface IStateListener {
        void onMediaPause();

        void onMediaStart();

        void onMediaStop();
    }

    public static final class Singleton {
        private static final MediaPlayManager instance = new MediaPlayManager(0);

        private Singleton() {
        }
    }

    public /* synthetic */ MediaPlayManager(int i3) {
        this();
    }

    public static MediaPlayManager getInstance() {
        return Singleton.instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(MediaPlayer mediaPlayer) {
        stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i3) {
        if (i3 == -3) {
            e.e(TAG, "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
            return;
        }
        if (i3 == -2) {
            e.e(TAG, "AUDIOFOCUS_LOSS_TRANSIENT");
            return;
        }
        if (i3 == -1) {
            e.e(TAG, "AUDIOFOCUS_LOSS");
            stop();
        } else {
            if (i3 != 1) {
                return;
            }
            e.e(TAG, "AUDIOFOCUS_GAIN");
        }
    }

    private void notifyOnPause() {
        Iterator<IStateListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onMediaPause();
        }
    }

    private void notifyOnStart() {
        Iterator<IStateListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onMediaStart();
        }
    }

    private void notifyOnStop() {
        Iterator<IStateListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onMediaStop();
        }
    }

    private void setMaxVolume() {
        int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(3);
        this.currentMediaVolume = this.mAudioManager.getStreamVolume(3);
        setVolume(streamMaxVolume);
    }

    private void setVolume(int i3) {
        e.e(TAG, n.e(i3, "setVolume: "));
        this.mAudioManager.setStreamVolume(3, i3, 0);
    }

    public void addStateListener(IStateListener iStateListener) {
        if (iStateListener == null || this.listeners.contains(iStateListener)) {
            return;
        }
        this.listeners.add(iStateListener);
    }

    public void init() {
        Context appContext = ContextUtil.getAppContext();
        this.mAudioManager = (AudioManager) appContext.getSystemService("audio");
        this.mMediaPlayer = new MediaPlayer();
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = appContext.getAssets().openFd("find.wav");
            try {
                this.mMediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                this.mMediaPlayer.prepare();
                this.mMediaPlayer.setLooping(true);
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setWillPauseWhenDucked(true).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.mListener, this.mHandler).build();
                    this.audioFocusRequest = audioFocusRequestBuild;
                    this.mAudioManager.requestAudioFocus(audioFocusRequestBuild);
                }
                this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.yscoco.kanha.manager.a
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        this.f8170a.lambda$init$1(mediaPlayer);
                    }
                });
            } catch (IOException e7) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                e7.printStackTrace(new PrintStream(byteArrayOutputStream));
                e.e(TAG, n.h("init failed ", byteArrayOutputStream.toString()));
                e7.printStackTrace();
            }
        } catch (IOException e8) {
            throw new RuntimeException(e8);
        }
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void pause() {
        if (this.mMediaPlayer == null) {
            return;
        }
        int i3 = this.currentMediaVolume;
        if (i3 != -1 && this.isPlay) {
            setVolume(i3);
        }
        this.mMediaPlayer.pause();
        this.isPlay = false;
        notifyOnPause();
    }

    public void play(boolean z4) {
        this.isMaxVolume = z4;
        try {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                this.mMediaPlayer.stop();
                this.mMediaPlayer.release();
            }
            init();
            start();
            if (z4) {
                setMaxVolume();
            }
            this.isPlay = true;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void removeStateListener(IStateListener iStateListener) {
        this.listeners.remove(iStateListener);
    }

    public void start() {
        if (this.mMediaPlayer == null) {
            e.e(TAG, "start: mMediaPlayer is null");
            return;
        }
        e.e(TAG, "start: ");
        this.mMediaPlayer.start();
        notifyOnStart();
    }

    public void stop() {
        AudioManager audioManager;
        AudioFocusRequest audioFocusRequest;
        try {
            if (this.mMediaPlayer != null) {
                int i3 = this.currentMediaVolume;
                if (i3 != -1 && this.isPlay) {
                    setVolume(i3);
                    e.e(TAG, "begin " + this.currentMediaVolume);
                }
                this.isPlay = false;
                if (this.mMediaPlayer.isPlaying()) {
                    this.mMediaPlayer.stop();
                }
                this.mMediaPlayer.release();
                this.mMediaPlayer = null;
            }
            e.e(TAG, "stop: ");
            if (Build.VERSION.SDK_INT >= 26 && (audioManager = this.mAudioManager) != null && (audioFocusRequest = this.audioFocusRequest) != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
            notifyOnStop();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private MediaPlayManager() {
        this.currentMediaVolume = -1;
        this.listeners = new ArrayList();
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.yscoco.kanha.manager.MediaPlayManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.mListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.yscoco.kanha.manager.b
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i3) {
                this.f8171a.lambda$new$0(i3);
            }
        };
    }
}
