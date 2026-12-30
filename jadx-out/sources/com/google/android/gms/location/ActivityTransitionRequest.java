package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.viewpager2.widget.a;
import c3.m;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new d(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3658e = new a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3662d;

    public ActivityTransitionRequest(ArrayList arrayList, String str, ArrayList arrayList2, String str2) {
        m.e(arrayList, "transitions can't be null");
        m.a("transitions can't be empty.", !arrayList.isEmpty());
        TreeSet treeSet = new TreeSet(f3658e);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ActivityTransition activityTransition = (ActivityTransition) obj;
            m.a(String.format("Found duplicated transition: %s.", activityTransition), treeSet.add(activityTransition));
        }
        this.f3659a = Collections.unmodifiableList(arrayList);
        this.f3660b = str;
        this.f3661c = arrayList2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList2);
        this.f3662d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (m.g(this.f3659a, activityTransitionRequest.f3659a) && m.g(this.f3660b, activityTransitionRequest.f3660b) && m.g(this.f3662d, activityTransitionRequest.f3662d) && m.g(this.f3661c, activityTransitionRequest.f3661c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f3659a.hashCode() * 31;
        String str = this.f3660b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.f3661c;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f3662d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f3659a);
        String strValueOf2 = String.valueOf(this.f3661c);
        int length = strValueOf.length();
        String str = this.f3660b;
        int length2 = String.valueOf(str).length();
        int length3 = strValueOf2.length();
        String str2 = this.f3662d;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 12 + length3 + 18 + String.valueOf(str2).length() + 1);
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(strValueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append("', mClients=");
        sb.append(strValueOf2);
        sb.append(", mAttributionTag=");
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        m.d(parcel);
        int iT = e.T(parcel, 20293);
        e.S(parcel, 1, this.f3659a);
        e.P(parcel, 2, this.f3660b);
        e.S(parcel, 3, this.f3661c);
        e.P(parcel, 4, this.f3662d);
        e.V(parcel, iT);
    }
}
