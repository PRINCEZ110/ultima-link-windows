package com.jieli.bluetooth.bean.command.setting;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.bean.settings.v0.BoundDeviceState;
import com.jieli.bluetooth.bean.settings.v0.BrightnessSetting;
import com.jieli.bluetooth.bean.settings.v0.FlashlightSetting;
import com.jieli.bluetooth.bean.settings.v0.FunctionResource;
import com.jieli.bluetooth.bean.settings.v0.SDKMessage;
import com.jieli.bluetooth.bean.settings.v0.ScreenInfo;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;
import com.jieli.bluetooth.bean.settings.v0.tone.ReplaceToneFunction;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PublicSettingsCmd extends CommandBase<Param, Response> {
    public PublicSettingsCmd(Param param) {
        this(2, param);
    }

    public static class Param extends BaseParameter implements IDataOp {
        private SettingData settingData;

        public Param() {
            this.settingData = new SettingData(new byte[0]);
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public SettingData getSettingData() {
            return this.settingData;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            return this.settingData.parseData(bArr);
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            return this.settingData.toData();
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "Param{settingData=" + this.settingData + '}';
        }

        public Param(SettingData settingData) {
            new SettingData(new byte[0]);
            this.settingData = settingData;
        }
    }

    public static class ResultParam extends Param {
        private int result;

        public ResultParam() {
            this.result = -1;
        }

        public int getResult() {
            return this.result;
        }

        @Override // com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.result = CHexConver.byteToInt(bArr[0]);
            return super.parseData(bArr);
        }

        @Override // com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            return new byte[]{(byte) this.result};
        }

        @Override // com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("ResultParam{result="), this.result, '}');
        }

        public ResultParam(int i3) {
            super(new SettingData(new byte[0]));
            this.result = i3;
        }
    }

    public PublicSettingsCmd(int i3, Param param) {
        super(51, "PublicSettingsCmd", i3);
        setParam(param);
    }

    public static class Response extends CommonResponse implements IDataOp {
        private int result;
        private SettingData settingData;

        public Response(byte[] bArr) {
            this.result = -1;
            setRawData(bArr);
            parseData(bArr);
        }

        public int getResult() {
            return this.result;
        }

        public SettingData getSettingData() {
            return this.settingData;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.result = CHexConver.byteToInt(bArr[0]);
            if (bArr.length <= 1) {
                return 1;
            }
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 1, bArr2, 0, length);
            if (this.settingData == null) {
                this.settingData = new SettingData(new byte[0]);
            }
            int data = this.settingData.parseData(bArr2);
            if (data > 0 && this.settingData.getVersion() == 0) {
                switch (new SettingFunction(bArr2).getFunction()) {
                    case 1:
                        this.settingData = new BrightnessSetting(bArr2);
                        break;
                    case 2:
                        this.settingData = new FlashlightSetting(bArr2);
                        break;
                    case 3:
                        this.settingData = new BoundDeviceState(bArr2);
                        break;
                    case 4:
                        this.settingData = new FunctionResource(bArr2);
                        break;
                    case 6:
                        this.settingData = new ReplaceToneFunction(bArr2);
                        break;
                    case 7:
                        this.settingData = new ScreenInfo(bArr2);
                        break;
                    case 8:
                        this.settingData = new SDKMessage(bArr2);
                        break;
                }
            }
            return 1 + data;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.result);
                SettingData settingData = this.settingData;
                if (settingData != null) {
                    byteArrayOutputStream.write(settingData.toData());
                }
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e7) {
                throw new RuntimeException(e7);
            }
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "Response{result=" + this.result + ", settingData=" + this.settingData + '}';
        }

        public Response(int i3, SettingData settingData) {
            this.result = i3;
            this.settingData = settingData;
        }
    }
}
