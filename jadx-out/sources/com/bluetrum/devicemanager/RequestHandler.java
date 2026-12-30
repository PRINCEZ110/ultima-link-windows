package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes.dex */
class RequestHandler {
    static final int DEFAULT_PAYLOAD_SIZE = 20;
    private static final int HEAD_SIZE = 5;
    private static final String TAG = "RequestHandler";
    private byte hostSeqNum;
    private final RequestSplitter splitter;

    public RequestHandler() {
        this(new RequestSplitter(15));
    }

    public int getMaxPayloadSize() {
        return this.splitter.getMaxPayloadSize();
    }

    public synchronized Deque<byte[]> handleRequest(Request request) {
        LinkedBlockingDeque linkedBlockingDeque;
        try {
            byte[] payload = request.getPayload();
            int length = payload.length;
            linkedBlockingDeque = new LinkedBlockingDeque();
            if (length == 0) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
                byteBufferAllocate.put(this.hostSeqNum);
                byteBufferAllocate.put(request.getCommand());
                byteBufferAllocate.put(request.getCommandType());
                byteBufferAllocate.put((byte) 0);
                byteBufferAllocate.put((byte) 0);
                linkedBlockingDeque.add(byteBufferAllocate.array());
                this.hostSeqNum = (byte) ((this.hostSeqNum + 1) & 15);
            } else {
                int fragNum = this.splitter.getFragNum(length);
                for (int i3 = 0; i3 < fragNum; i3++) {
                    byte[] bArrChunk = this.splitter.chunk(payload, i3);
                    int length2 = bArrChunk.length;
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length2 + 5);
                    byteBufferAllocate2.put(this.hostSeqNum);
                    byteBufferAllocate2.put(request.getCommand());
                    byteBufferAllocate2.put(request.getCommandType());
                    byteBufferAllocate2.put((byte) ((((fragNum - 1) << 4) & 240) | (i3 & 15)));
                    byteBufferAllocate2.put((byte) length2);
                    byteBufferAllocate2.put(bArrChunk);
                    linkedBlockingDeque.add(byteBufferAllocate2.array());
                    this.hostSeqNum = (byte) ((this.hostSeqNum + 1) & 15);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return linkedBlockingDeque;
    }

    public void reset() {
        this.hostSeqNum = (byte) 0;
    }

    public void setMaxPacketSize(int i3) {
        this.splitter.setMaxPayloadSize(i3 - 5);
    }

    public RequestHandler(RequestSplitter requestSplitter) {
        this.hostSeqNum = (byte) 0;
        this.splitter = requestSplitter;
    }
}
