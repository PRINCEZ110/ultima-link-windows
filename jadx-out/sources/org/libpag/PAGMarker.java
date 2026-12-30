package org.libpag;

/* JADX INFO: loaded from: classes.dex */
public class PAGMarker {
    public String mComment;
    public long mDuration;
    public long mStartTime;

    public PAGMarker(long j2, long j5, String str) {
        this.mStartTime = j2;
        this.mDuration = j5;
        this.mComment = str;
    }
}
