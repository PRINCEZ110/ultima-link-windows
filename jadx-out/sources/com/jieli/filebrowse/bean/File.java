package com.jieli.filebrowse.bean;

import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class File extends FileStruct {
    public static final String ROOT_DIR_NAME = "ROOT";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Folder f6076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6077h;

    public File(Folder folder) {
        this.f6076g = folder;
        this.f6077h = folder == null ? 0 : folder.getLevel() + 1;
    }

    public static Folder createRootFolder(int i3) {
        return new Folder(null, true, 0, 1, ROOT_DIR_NAME, (byte) i3);
    }

    public PathData convertPathData(SDCardBean sDCardBean, short s4, int i3) {
        if (sDCardBean.getIndex() != getDevIndex()) {
            return null;
        }
        boolean zIsFile = isFile();
        return new PathData(zIsFile ? 1 : 0, s4, i3, sDCardBean.getDevHandler(), getClusterArray());
    }

    public abstract List<Integer> getClusterArray();

    public FileStruct getFileStruct() {
        return new FileStruct(isFile(), isUnicode(), getCluster(), getFileNum(), getName(), getDevIndex());
    }

    public int getLevel() {
        return this.f6077h;
    }

    public Folder getParent() {
        return this.f6076g;
    }

    public String getPath() {
        if (this.f6076g == null) {
            return "/" + getName();
        }
        return this.f6076g.getPath() + "/" + getName();
    }

    public byte[] getPathData() {
        List<Integer> clusterArray = getClusterArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int size = clusterArray.size() - 1; size >= 0; size--) {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(clusterArray.get(size).intValue()));
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getRelativePath() {
        String path = getPath();
        return path.startsWith("/ROOT") ? path.substring(5) : path;
    }

    public boolean isFolder() {
        return !isFile();
    }

    @Override // com.jieli.filebrowse.bean.FileStruct
    public String toString() {
        return "File{parent=" + this.f6076g + ",\n level=" + this.f6077h + ", isFile=" + isFile() + ", isUnicode=" + isUnicode() + ", cluster=" + getCluster() + ", devIndex=" + ((int) getDevIndex()) + ", fileNum=" + getFileNum() + ", name=\"" + getName() + "\", path=\"" + getPath() + "\"}";
    }

    public File(Folder folder, FileStruct fileStruct) {
        this(folder, fileStruct.isFile(), fileStruct.isUnicode(), fileStruct.getCluster(), fileStruct.getFileNum(), fileStruct.getName(), fileStruct.getDevIndex());
    }

    public File(Folder folder, boolean z4, boolean z6, int i3, int i6, String str, byte b3) {
        super(z4, z6, i3, i6, str, b3);
        this.f6076g = folder;
        this.f6077h = folder == null ? 0 : folder.getLevel() + 1;
    }
}
