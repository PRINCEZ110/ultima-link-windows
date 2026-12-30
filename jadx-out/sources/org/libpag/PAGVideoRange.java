package org.libpag;

/* JADX INFO: loaded from: classes.dex */
public class PAGVideoRange {
    public long endTime;
    public long playDuration;
    public boolean reversed;
    public long startTime;

    public PAGVideoRange(long j2, long j5, long j6, boolean z4) {
        this.startTime = j2;
        this.endTime = j5;
        this.playDuration = j6;
        this.reversed = z4;
    }
}
