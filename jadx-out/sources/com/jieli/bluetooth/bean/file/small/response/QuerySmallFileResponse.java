package com.jieli.bluetooth.bean.file.small.response;

import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QuerySmallFileResponse extends SmallFileTransferCmd.Response {
    private final int fileType;
    private final List<SmallFileInfo> files;
    private int version;

    public QuerySmallFileResponse(int i3) {
        this(i3, 0, new ArrayList());
    }

    private static byte[] buildResponseData(int i3, List<SmallFileInfo> list) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            Iterator<SmallFileInfo> it = list.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(it.next().toData());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getFileType() {
        return this.fileType;
    }

    public List<SmallFileInfo> getFiles() {
        return this.files;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 0) {
            byte[] responseData = getResponseData();
            if (responseData.length >= 1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.version = CHexConver.byteToInt(byteBufferWrap.get());
                byte[] bArr2 = new byte[0];
                if (byteBufferWrap.remaining() > 0) {
                    bArr2 = new byte[byteBufferWrap.remaining()];
                    byteBufferWrap.get(bArr2);
                }
                List<SmallFileInfo> smallFileInfoList = SmallFileInfo.parseSmallFileInfoList(this.fileType, this.version, bArr2);
                this.files.clear();
                this.files.addAll(smallFileInfoList);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "QuerySmallFileResponse{fileType=" + SmallFileData.printSmallFileType(this.fileType) + ", version=" + this.version + ", files=" + this.files + '}';
    }

    public QuerySmallFileResponse(int i3, int i6, List<SmallFileInfo> list) {
        super(0, buildResponseData(i6, list));
        this.fileType = i3;
        this.version = i6;
        this.files = list;
    }
}
