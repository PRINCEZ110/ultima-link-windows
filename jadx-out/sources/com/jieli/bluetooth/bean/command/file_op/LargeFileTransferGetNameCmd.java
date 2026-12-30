package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class LargeFileTransferGetNameCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    private static final String TAG = "LargeFileTransferGetNameCmd";

    public static class Param extends BaseParameter {
        private String encodeType = StandardCharsets.UTF_16LE.name();
        private boolean isOtherEncode;
        private final String name;
        private final int renameTime;

        public Param(String str, int i3) {
            this.name = str;
            this.renameTime = i3;
        }

        private byte[] getNameData(String str, int i3) {
            return this.isOtherEncode ? getNameDataByOther(str, i3) : getNameDataByDefault(str, i3);
        }

        private byte[] getNameDataByDefault(String str, int i3) {
            byte[] bytes;
            byte[] bytes2;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i3 > 0) {
                String strE = n.e(i3, "000");
                strSubstring = strE.substring(strE.length() - 3);
            }
            String strY = n.y(strSubstring2, strSubstring);
            try {
                bytes = strY.getBytes("gbk");
            } catch (UnsupportedEncodingException e7) {
                e7.printStackTrace();
                bytes = strY.getBytes();
            }
            if (bytes.length < 9 && strSubstring3.length() < 5) {
                String strY2 = n.y(strY, strSubstring3);
                try {
                    bytes2 = strY2.getBytes("gbk");
                } catch (UnsupportedEncodingException e8) {
                    e8.printStackTrace();
                    bytes2 = strY2.getBytes();
                }
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "获取文件名称 \tretryName = " + i3 + "\tname = " + strReplaceAll + "\tshortName = " + strY2);
                byte[] bArr = new byte[bytes2.length + 2];
                System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
                return bArr;
            }
            String str2 = strSubstring2 + strSubstring + strSubstring3;
            JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "获取文件名称 \tretryName = " + i3 + "\tname = " + strReplaceAll + "\tlenName = " + str2);
            byte[] bytes3 = "\\U".getBytes();
            byte[] bytes4 = str2.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr2 = new byte[bytes3.length + bytes4.length + 2];
            System.arraycopy(bytes3, 0, bArr2, 0, bytes3.length);
            System.arraycopy(bytes4, 0, bArr2, bytes3.length, bytes4.length);
            JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "data : " + CHexConver.byte2HexStr(bArr2));
            return bArr2;
        }

        private byte[] getNameDataByOther(String str, int i3) {
            String strName = TextUtils.isEmpty(this.encodeType) ? StandardCharsets.UTF_16LE.name() : this.encodeType;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i3 > 0) {
                String strE = n.e(i3, "000");
                strSubstring = strE.substring(strE.length() - 3);
            }
            try {
                String str2 = strSubstring2 + strSubstring + strSubstring3;
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "获取文件名称 \tretryName = " + i3 + "\tname = " + strReplaceAll + "\tlenName = " + str2);
                byte[] bytes = "\\U".getBytes();
                byte[] bytes2 = str2.getBytes(strName);
                byte[] bArr = new byte[bytes.length + bytes2.length + 2];
                System.arraycopy(bytes, 0, bArr, 0, bytes.length);
                System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "data : " + CHexConver.byte2HexStr(bArr));
                return bArr;
            } catch (UnsupportedEncodingException e7) {
                e7.printStackTrace();
                return new byte[0];
            }
        }

        public String getEncodeType() {
            return this.encodeType;
        }

        public String getName() {
            return this.name;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return this.name.isEmpty() ? new byte[0] : getNameData(this.name, this.renameTime);
        }

        public int getRenameTime() {
            return this.renameTime;
        }

        public boolean isOtherEncode() {
            return this.isOtherEncode;
        }

        public Param setEncodeType(String str) {
            this.encodeType = str;
            return this;
        }

        public Param setOtherEncode(boolean z4) {
            this.isOtherEncode = z4;
            return this;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{name='");
            sb.append(this.name);
            sb.append("', renameTime=");
            sb.append(this.renameTime);
            sb.append(", isOtherEncode=");
            sb.append(this.isOtherEncode);
            sb.append(", encodeType='");
            return n.m(sb, this.encodeType, "'}");
        }
    }

    public LargeFileTransferGetNameCmd(Param param) {
        super(32, TAG, param);
    }
}
