package com.jieli.bluetooth.bean.file;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.Folder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class BrowseResult implements Parcelable {
    public static final Parcelable.Creator<BrowseResult> CREATOR = new Parcelable.Creator<BrowseResult>() { // from class: com.jieli.bluetooth.bean.file.BrowseResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrowseResult createFromParcel(Parcel parcel) {
            return new BrowseResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BrowseResult[] newArray(int i3) {
            return new BrowseResult[i3];
        }
    };
    private final List<FileStruct> files;
    private final boolean isEnd;
    private final Folder parent;

    public BrowseResult(Folder folder, List<FileStruct> list, boolean z4) {
        this.parent = folder;
        this.files = list;
        this.isEnd = z4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<FileStruct> getFiles() {
        return this.files;
    }

    public Folder getParent() {
        return this.parent;
    }

    public boolean isEnd() {
        return this.isEnd;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BrowseResult{parent=");
        sb.append(this.parent);
        sb.append(", files=");
        sb.append(this.files);
        sb.append(", isEnd=");
        return n.n(sb, this.isEnd, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.parent, i3);
        parcel.writeTypedList(this.files);
        parcel.writeByte(this.isEnd ? (byte) 1 : (byte) 0);
    }

    public BrowseResult(Parcel parcel) {
        this.parent = (Folder) parcel.readParcelable(Folder.class.getClassLoader());
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(FileStruct.CREATOR);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.files = arrayListCreateTypedArrayList;
        this.isEnd = parcel.readByte() != 0;
    }
}
