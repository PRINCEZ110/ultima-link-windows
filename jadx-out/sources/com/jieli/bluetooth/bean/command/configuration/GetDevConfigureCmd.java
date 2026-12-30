package com.jieli.bluetooth.bean.command.configuration;

import com.jieli.bluetooth.bean.base.CommandWithResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.configuration.DongleConfiguration;
import com.jieli.bluetooth.bean.configuration.SoundBoxConfiguration;
import com.jieli.bluetooth.bean.configuration.TwsHeadsetConfiguration;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.interfaces.IDataOp;

/* JADX INFO: loaded from: classes.dex */
public class GetDevConfigureCmd extends CommandWithResponse<Response> {

    public static class Response extends CommonResponse implements IDataOp {
        private DeviceConfiguration deviceConfiguration;

        public Response() {
            this(new DeviceConfiguration());
        }

        public byte[] getData() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            return deviceConfiguration == null ? new byte[0] : deviceConfiguration.getData();
        }

        public DeviceConfiguration getDeviceConfiguration() {
            return this.deviceConfiguration;
        }

        public int getProductFlag() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            if (deviceConfiguration == null) {
                return -1;
            }
            return deviceConfiguration.getType();
        }

        public int getVersion() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            if (deviceConfiguration == null) {
                return 0;
            }
            return deviceConfiguration.getVersion();
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            DeviceConfiguration twsHeadsetConfiguration;
            if (bArr == null || bArr.length < 2) {
                return 0;
            }
            setRawData(bArr);
            if (this.deviceConfiguration == null) {
                this.deviceConfiguration = new DeviceConfiguration();
            }
            int data = this.deviceConfiguration.parseData(bArr);
            if (data > 0) {
                int type = this.deviceConfiguration.getType();
                if (type == 1) {
                    twsHeadsetConfiguration = new TwsHeadsetConfiguration();
                } else if (type != 2) {
                    twsHeadsetConfiguration = type != 3 ? null : new DongleConfiguration();
                } else {
                    twsHeadsetConfiguration = new SoundBoxConfiguration();
                }
                if (twsHeadsetConfiguration != null && twsHeadsetConfiguration.parseData(bArr) > 0) {
                    this.deviceConfiguration = twsHeadsetConfiguration;
                }
            }
            return data;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration;
            return deviceConfiguration == null ? new byte[0] : deviceConfiguration.toData();
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "Response{deviceConfiguration=" + this.deviceConfiguration + '}';
        }

        public Response(DeviceConfiguration deviceConfiguration) {
            this.deviceConfiguration = deviceConfiguration;
        }
    }

    public GetDevConfigureCmd() {
        super(Command.CMD_GET_DEVICE_CONFIG_INFO, "GetDevConfigureCmd");
    }
}
