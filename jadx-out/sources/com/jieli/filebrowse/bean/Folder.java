package com.jieli.filebrowse.bean;

import a3.n;
import com.jieli.bluetooth.impl.rcsp.auracast.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Folder extends File {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient List<File> f6083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6084j;

    public Folder(Folder folder) {
        super(folder);
        this.f6083i = new ArrayList();
        this.f6084j = false;
    }

    public void addFiles(List<File> list) {
        addFiles(list, false);
    }

    public void clean() {
        for (File file : this.f6083i) {
            if (file.isFolder()) {
                ((Folder) file).clean();
            }
        }
        this.f6083i.clear();
        setLoadFinished(false);
    }

    public int getChildCount() {
        return this.f6083i.size();
    }

    public File getChildFile(int i3) {
        for (File file : this.f6083i) {
            if (file.getCluster() == i3) {
                return file;
            }
        }
        return null;
    }

    public List<FileStruct> getChildFileStructs() {
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = this.f6083i.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFileStruct());
        }
        return arrayList;
    }

    @Override // com.jieli.filebrowse.bean.File
    public List<Integer> getClusterArray() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(getCluster()));
        for (Folder parent = getParent(); parent != null; parent = parent.getParent()) {
            int cluster = parent.getCluster();
            if (arrayList.contains(Integer.valueOf(cluster))) {
                break;
            }
            arrayList.add(Integer.valueOf(cluster));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public boolean isEndElement(FileStruct fileStruct) {
        if (!this.f6083i.isEmpty() && this.f6084j) {
            List<File> list = this.f6083i;
            if (list.get(list.size() - 1).getCluster() == fileStruct.getCluster()) {
                return true;
            }
        }
        return false;
    }

    public boolean isLoadFinished(boolean z4) {
        return this.f6084j;
    }

    public boolean isRootFolder() {
        return isFolder() && getCluster() == 0 && File.ROOT_DIR_NAME.equals(getName());
    }

    public boolean removeFile(int i3) {
        return removeFile(getChildFile(i3));
    }

    public void setLoadFinished(boolean z4) {
        this.f6084j = z4;
    }

    @Override // com.jieli.filebrowse.bean.File, com.jieli.filebrowse.bean.FileStruct
    public String toString() {
        StringBuilder sb = new StringBuilder("Folder{parent=");
        sb.append(getParent());
        sb.append(",\n level=");
        sb.append(getLevel());
        sb.append(", isUnicode=");
        sb.append(isUnicode());
        sb.append(", cluster=");
        sb.append(getCluster());
        sb.append(", devIndex=");
        sb.append((int) getDevIndex());
        sb.append(", name=\"");
        sb.append(getName());
        sb.append("\", path=\"");
        sb.append(getPath());
        sb.append("\", isLoadFinish=");
        return n.n(sb, this.f6084j, '}');
    }

    public void addFiles(List<File> list, boolean z4) {
        if (z4) {
            this.f6083i.clear();
        }
        boolean z6 = false;
        for (File file : list) {
            if (!this.f6083i.contains(file)) {
                this.f6083i.add(file);
                z6 = true;
            }
        }
        if (z6) {
            Collections.sort(this.f6083i, new g(1));
        }
    }

    public boolean removeFile(File file) {
        if (file == null) {
            return false;
        }
        return this.f6083i.remove(file);
    }

    public File getChildFile(String str) {
        if (str == null) {
            return null;
        }
        for (File file : this.f6083i) {
            if (str.equalsIgnoreCase(file.getRelativePath())) {
                return file;
            }
        }
        return null;
    }

    public Folder(Folder folder, FileStruct fileStruct) {
        super(folder, fileStruct);
        this.f6083i = new ArrayList();
        this.f6084j = false;
    }

    public Folder(Folder folder, boolean z4, int i3, int i6, String str, byte b3) {
        super(folder, false, z4, i3, i6, str, b3);
        this.f6083i = new ArrayList();
        this.f6084j = false;
    }
}
