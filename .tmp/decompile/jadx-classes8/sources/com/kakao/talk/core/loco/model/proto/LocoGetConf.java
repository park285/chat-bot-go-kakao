package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.A;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.U;
import com.google.protobuf.g0;
import com.google.protobuf.p;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class LocoGetConf extends GeneratedMessageLite<LocoGetConf, b> implements U {
    public static final int CONN_INFO_FOR_CELLULAR_FIELD_NUMBER = 3;
    public static final int CONN_INFO_FOR_WIFI_FIELD_NUMBER = 4;
    private static final LocoGetConf DEFAULT_INSTANCE;
    public static final int ETC_FIELD_NUMBER = 6;
    private static volatile g0<LocoGetConf> PARSER = null;
    public static final int REVISION_FIELD_NUMBER = 1;
    public static final int TICKET_FIELD_NUMBER = 2;
    public static final int TRAILER_HIGH_INFO_FIELD_NUMBER = 7;
    public static final int TRAILER_INFO_FIELD_NUMBER = 5;
    private int bitField0_;
    private ConnInfo connInfoForCellular_;
    private ConnInfo connInfoForWifi_;
    private EtcInfo etc_;
    private int revision_;
    private TicketInfo ticket_;
    private TrailerHighInfo trailerHighInfo_;
    private TrailerInfo trailerInfo_;

    public static final class ConnInfo extends GeneratedMessageLite<ConnInfo, a> implements U {
        public static final int BG_KEEP_ITV_FIELD_NUMBER = 1;
        public static final int BG_PING_ITV_FIELD_NUMBER = 3;
        public static final int BG_RECONN_ITV_FIELD_NUMBER = 2;
        public static final int BLOCK_SEND_BUF_SIZE_FIELD_NUMBER = 10;
        public static final int CONN_TIMEOUT_FIELD_NUMBER = 5;
        private static final ConnInfo DEFAULT_INSTANCE;
        public static final int FG_PING_ITV_FIELD_NUMBER = 4;
        public static final int IN_SEG_TIMEOUT_FIELD_NUMBER = 7;
        public static final int OUT_SEG_TIMEOUT_FIELD_NUMBER = 8;
        private static volatile g0<ConnInfo> PARSER = null;
        public static final int PORTS_FIELD_NUMBER = 9;
        public static final int RECV_HEADER_TIMEOUT_FIELD_NUMBER = 6;
        private int bgKeepItv_;
        private int bgPingItv_;
        private int bgReconnItv_;
        private int blockSendBufSize_;
        private int connTimeout_;
        private int fgPingItv_;
        private int inSegTimeout_;
        private int outSegTimeout_;
        private int portsMemoizedSerializedSize = -1;
        private A.g ports_ = GeneratedMessageLite.emptyIntList();
        private int recvHeaderTimeout_;

        public static final class a extends GeneratedMessageLite.b<ConnInfo, a> implements U {
            public a B(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setConnTimeout(i);
                return this;
            }

            public a C(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setFgPingItv(i);
                return this;
            }

            public a D(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setInSegTimeout(i);
                return this;
            }

            public a E(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setOutSegTimeout(i);
                return this;
            }

            public a F(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setRecvHeaderTimeout(i);
                return this;
            }

            public a u(Iterable<? extends Integer> iterable) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).addAllPorts(iterable);
                return this;
            }

            public List<Integer> v() {
                return Collections.unmodifiableList(((ConnInfo) ((GeneratedMessageLite.b) this).D).getPortsList());
            }

            public a w(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setBgKeepItv(i);
                return this;
            }

            public a x(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setBgPingItv(i);
                return this;
            }

            public a y(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setBgReconnItv(i);
                return this;
            }

            public a z(int i) {
                m();
                ((ConnInfo) ((GeneratedMessageLite.b) this).D).setBlockSendBufSize(i);
                return this;
            }

            public a() {
                super(ConnInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            ConnInfo connInfo = new ConnInfo();
            DEFAULT_INSTANCE = connInfo;
            GeneratedMessageLite.registerDefaultInstance(ConnInfo.class, connInfo);
        }

        private ConnInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPorts(Iterable<? extends Integer> iterable) {
            ensurePortsIsMutable();
            com.google.protobuf.a.addAll(iterable, this.ports_);
        }

        private void addPorts(int i) {
            ensurePortsIsMutable();
            this.ports_.addInt(i);
        }

        private void clearBgKeepItv() {
            this.bgKeepItv_ = 0;
        }

        private void clearBgPingItv() {
            this.bgPingItv_ = 0;
        }

        private void clearBgReconnItv() {
            this.bgReconnItv_ = 0;
        }

        private void clearBlockSendBufSize() {
            this.blockSendBufSize_ = 0;
        }

        private void clearConnTimeout() {
            this.connTimeout_ = 0;
        }

        private void clearFgPingItv() {
            this.fgPingItv_ = 0;
        }

        private void clearInSegTimeout() {
            this.inSegTimeout_ = 0;
        }

        private void clearOutSegTimeout() {
            this.outSegTimeout_ = 0;
        }

        private void clearPorts() {
            this.ports_ = GeneratedMessageLite.emptyIntList();
        }

        private void clearRecvHeaderTimeout() {
            this.recvHeaderTimeout_ = 0;
        }

        private void ensurePortsIsMutable() {
            A.g gVar = this.ports_;
            if (gVar.isModifiable()) {
                return;
            }
            this.ports_ = GeneratedMessageLite.mutableCopy(gVar);
        }

        public static ConnInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ConnInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static g0<ConnInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBgKeepItv(int i) {
            this.bgKeepItv_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBgPingItv(int i) {
            this.bgPingItv_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBgReconnItv(int i) {
            this.bgReconnItv_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBlockSendBufSize(int i) {
            this.blockSendBufSize_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnTimeout(int i) {
            this.connTimeout_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFgPingItv(int i) {
            this.fgPingItv_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInSegTimeout(int i) {
            this.inSegTimeout_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutSegTimeout(int i) {
            this.outSegTimeout_ = i;
        }

        private void setPorts(int i, int i2) {
            ensurePortsIsMutable();
            this.ports_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecvHeaderTimeout(int i) {
            this.recvHeaderTimeout_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            GeneratedMessageLite.c cVar;
            int i = a.a[fVar.ordinal()];
            switch (i) {
                case 1:
                    return new ConnInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\n\n\u0000\u0001\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b\u0004\t'\n\u0004", new Object[]{"bgKeepItv_", "bgReconnItv_", "bgPingItv_", "fgPingItv_", "connTimeout_", "recvHeaderTimeout_", "inSegTimeout_", "outSegTimeout_", "ports_", "blockSendBufSize_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    g0<ConnInfo> g0Var = PARSER;
                    if (g0Var != null) {
                        return g0Var;
                    }
                    synchronized (ConnInfo.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public int getBgKeepItv() {
            return this.bgKeepItv_;
        }

        public int getBgPingItv() {
            return this.bgPingItv_;
        }

        public int getBgReconnItv() {
            return this.bgReconnItv_;
        }

        public int getBlockSendBufSize() {
            return this.blockSendBufSize_;
        }

        public int getConnTimeout() {
            return this.connTimeout_;
        }

        public int getFgPingItv() {
            return this.fgPingItv_;
        }

        public int getInSegTimeout() {
            return this.inSegTimeout_;
        }

        public int getOutSegTimeout() {
            return this.outSegTimeout_;
        }

        public int getPorts(int i) {
            return this.ports_.getInt(i);
        }

        public int getPortsCount() {
            return this.ports_.size();
        }

        public List<Integer> getPortsList() {
            return this.ports_;
        }

        public int getRecvHeaderTimeout() {
            return this.recvHeaderTimeout_;
        }

        public static a newBuilder(ConnInfo connInfo) {
            return (a) DEFAULT_INSTANCE.createBuilder(connInfo);
        }

        public static ConnInfo parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static ConnInfo parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
        }

        public static ConnInfo parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
        }

        public static ConnInfo parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
        }

        public static ConnInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ConnInfo parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
        }

        public static ConnInfo parseFrom(InputStream inputStream) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnInfo parseFrom(InputStream inputStream, p pVar) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static ConnInfo parseFrom(com.google.protobuf.i iVar) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
        }

        public static ConnInfo parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
            return (ConnInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
        }
    }

    public static final class EtcInfo extends GeneratedMessageLite<EtcInfo, a> implements U {
        public static final int CONNECTIVITY_CHECK_URL_FIELD_NUMBER = 5;
        private static final EtcInfo DEFAULT_INSTANCE;
        private static volatile g0<EtcInfo> PARSER = null;
        public static final int TRACE_ROUTE_HOST6_FIELD_NUMBER = 4;
        public static final int TRACE_ROUTE_HOST_FIELD_NUMBER = 3;
        public static final int WAKE_LOCK_TIMEOUT_FIELD_NUMBER = 2;
        public static final int WRITE_RETRY_TIMEOUT_FIELD_NUMBER = 1;
        private int wakeLockTimeout_;
        private int writeRetryTimeout_;
        private A.i<String> traceRouteHost_ = GeneratedMessageLite.emptyProtobufList();
        private A.i<String> traceRouteHost6_ = GeneratedMessageLite.emptyProtobufList();
        private String connectivityCheckUrl_ = "";

        public static final class a extends GeneratedMessageLite.b<EtcInfo, a> implements U {
            public a B(int i) {
                m();
                ((EtcInfo) ((GeneratedMessageLite.b) this).D).setWriteRetryTimeout(i);
                return this;
            }

            public a u(Iterable<String> iterable) {
                m();
                ((EtcInfo) ((GeneratedMessageLite.b) this).D).addAllTraceRouteHost(iterable);
                return this;
            }

            public a v(Iterable<String> iterable) {
                m();
                ((EtcInfo) ((GeneratedMessageLite.b) this).D).addAllTraceRouteHost6(iterable);
                return this;
            }

            public List<String> w() {
                return Collections.unmodifiableList(((EtcInfo) ((GeneratedMessageLite.b) this).D).getTraceRouteHost6List());
            }

            public List<String> x() {
                return Collections.unmodifiableList(((EtcInfo) ((GeneratedMessageLite.b) this).D).getTraceRouteHostList());
            }

            public a y(String str) {
                m();
                ((EtcInfo) ((GeneratedMessageLite.b) this).D).setConnectivityCheckUrl(str);
                return this;
            }

            public a z(int i) {
                m();
                ((EtcInfo) ((GeneratedMessageLite.b) this).D).setWakeLockTimeout(i);
                return this;
            }

            public a() {
                super(EtcInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            EtcInfo etcInfo = new EtcInfo();
            DEFAULT_INSTANCE = etcInfo;
            GeneratedMessageLite.registerDefaultInstance(EtcInfo.class, etcInfo);
        }

        private EtcInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllTraceRouteHost(Iterable<String> iterable) {
            ensureTraceRouteHostIsMutable();
            com.google.protobuf.a.addAll(iterable, this.traceRouteHost_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllTraceRouteHost6(Iterable<String> iterable) {
            ensureTraceRouteHost6IsMutable();
            com.google.protobuf.a.addAll(iterable, this.traceRouteHost6_);
        }

        private void addTraceRouteHost(String str) {
            str.getClass();
            ensureTraceRouteHostIsMutable();
            this.traceRouteHost_.add(str);
        }

        private void addTraceRouteHost6(String str) {
            str.getClass();
            ensureTraceRouteHost6IsMutable();
            this.traceRouteHost6_.add(str);
        }

        private void addTraceRouteHost6Bytes(com.google.protobuf.h hVar) {
            com.google.protobuf.a.checkByteStringIsUtf8(hVar);
            ensureTraceRouteHost6IsMutable();
            this.traceRouteHost6_.add(hVar.L());
        }

        private void addTraceRouteHostBytes(com.google.protobuf.h hVar) {
            com.google.protobuf.a.checkByteStringIsUtf8(hVar);
            ensureTraceRouteHostIsMutable();
            this.traceRouteHost_.add(hVar.L());
        }

        private void clearConnectivityCheckUrl() {
            this.connectivityCheckUrl_ = getDefaultInstance().getConnectivityCheckUrl();
        }

        private void clearTraceRouteHost() {
            this.traceRouteHost_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearTraceRouteHost6() {
            this.traceRouteHost6_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearWakeLockTimeout() {
            this.wakeLockTimeout_ = 0;
        }

        private void clearWriteRetryTimeout() {
            this.writeRetryTimeout_ = 0;
        }

        private void ensureTraceRouteHost6IsMutable() {
            A.i<String> iVar = this.traceRouteHost6_;
            if (iVar.isModifiable()) {
                return;
            }
            this.traceRouteHost6_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        private void ensureTraceRouteHostIsMutable() {
            A.i<String> iVar = this.traceRouteHost_;
            if (iVar.isModifiable()) {
                return;
            }
            this.traceRouteHost_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        public static EtcInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static EtcInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EtcInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static g0<EtcInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectivityCheckUrl(String str) {
            str.getClass();
            this.connectivityCheckUrl_ = str;
        }

        private void setConnectivityCheckUrlBytes(com.google.protobuf.h hVar) {
            com.google.protobuf.a.checkByteStringIsUtf8(hVar);
            this.connectivityCheckUrl_ = hVar.L();
        }

        private void setTraceRouteHost(int i, String str) {
            str.getClass();
            ensureTraceRouteHostIsMutable();
            this.traceRouteHost_.set(i, str);
        }

        private void setTraceRouteHost6(int i, String str) {
            str.getClass();
            ensureTraceRouteHost6IsMutable();
            this.traceRouteHost6_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWakeLockTimeout(int i) {
            this.wakeLockTimeout_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWriteRetryTimeout(int i) {
            this.writeRetryTimeout_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            GeneratedMessageLite.c cVar;
            int i = a.a[fVar.ordinal()];
            switch (i) {
                case 1:
                    return new EtcInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0004\u0002\u0004\u0003Ț\u0004Ț\u0005Ȉ", new Object[]{"writeRetryTimeout_", "wakeLockTimeout_", "traceRouteHost_", "traceRouteHost6_", "connectivityCheckUrl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    g0<EtcInfo> g0Var = PARSER;
                    if (g0Var != null) {
                        return g0Var;
                    }
                    synchronized (EtcInfo.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public String getConnectivityCheckUrl() {
            return this.connectivityCheckUrl_;
        }

        public com.google.protobuf.h getConnectivityCheckUrlBytes() {
            return com.google.protobuf.h.p(this.connectivityCheckUrl_);
        }

        public String getTraceRouteHost(int i) {
            return (String) this.traceRouteHost_.get(i);
        }

        public String getTraceRouteHost6(int i) {
            return (String) this.traceRouteHost6_.get(i);
        }

        public com.google.protobuf.h getTraceRouteHost6Bytes(int i) {
            return com.google.protobuf.h.p((String) this.traceRouteHost6_.get(i));
        }

        public int getTraceRouteHost6Count() {
            return this.traceRouteHost6_.size();
        }

        public List<String> getTraceRouteHost6List() {
            return this.traceRouteHost6_;
        }

        public com.google.protobuf.h getTraceRouteHostBytes(int i) {
            return com.google.protobuf.h.p((String) this.traceRouteHost_.get(i));
        }

        public int getTraceRouteHostCount() {
            return this.traceRouteHost_.size();
        }

        public List<String> getTraceRouteHostList() {
            return this.traceRouteHost_;
        }

        public int getWakeLockTimeout() {
            return this.wakeLockTimeout_;
        }

        public int getWriteRetryTimeout() {
            return this.writeRetryTimeout_;
        }

        public static a newBuilder(EtcInfo etcInfo) {
            return (a) DEFAULT_INSTANCE.createBuilder(etcInfo);
        }

        public static EtcInfo parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static EtcInfo parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
        }

        public static EtcInfo parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
        }

        public static EtcInfo parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
        }

        public static EtcInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static EtcInfo parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
        }

        public static EtcInfo parseFrom(InputStream inputStream) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EtcInfo parseFrom(InputStream inputStream, p pVar) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static EtcInfo parseFrom(com.google.protobuf.i iVar) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
        }

        public static EtcInfo parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
            return (EtcInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
        }
    }

    public static final class TicketInfo extends GeneratedMessageLite<TicketInfo, a> implements U {
        private static final TicketInfo DEFAULT_INSTANCE;
        public static final int LSL6_FIELD_NUMBER = 2;
        public static final int LSL_FIELD_NUMBER = 1;
        private static volatile g0<TicketInfo> PARSER;
        private A.i<String> lsl_ = GeneratedMessageLite.emptyProtobufList();
        private A.i<String> lsl6_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.b<TicketInfo, a> implements U {
            public a u(Iterable<String> iterable) {
                m();
                ((TicketInfo) ((GeneratedMessageLite.b) this).D).addAllLsl(iterable);
                return this;
            }

            public a v(Iterable<String> iterable) {
                m();
                ((TicketInfo) ((GeneratedMessageLite.b) this).D).addAllLsl6(iterable);
                return this;
            }

            public List<String> w() {
                return Collections.unmodifiableList(((TicketInfo) ((GeneratedMessageLite.b) this).D).getLsl6List());
            }

            public List<String> x() {
                return Collections.unmodifiableList(((TicketInfo) ((GeneratedMessageLite.b) this).D).getLslList());
            }

            public a() {
                super(TicketInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            TicketInfo ticketInfo = new TicketInfo();
            DEFAULT_INSTANCE = ticketInfo;
            GeneratedMessageLite.registerDefaultInstance(TicketInfo.class, ticketInfo);
        }

        private TicketInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLsl(Iterable<String> iterable) {
            ensureLslIsMutable();
            com.google.protobuf.a.addAll(iterable, this.lsl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLsl6(Iterable<String> iterable) {
            ensureLsl6IsMutable();
            com.google.protobuf.a.addAll(iterable, this.lsl6_);
        }

        private void addLsl(String str) {
            str.getClass();
            ensureLslIsMutable();
            this.lsl_.add(str);
        }

        private void addLsl6(String str) {
            str.getClass();
            ensureLsl6IsMutable();
            this.lsl6_.add(str);
        }

        private void addLsl6Bytes(com.google.protobuf.h hVar) {
            com.google.protobuf.a.checkByteStringIsUtf8(hVar);
            ensureLsl6IsMutable();
            this.lsl6_.add(hVar.L());
        }

        private void addLslBytes(com.google.protobuf.h hVar) {
            com.google.protobuf.a.checkByteStringIsUtf8(hVar);
            ensureLslIsMutable();
            this.lsl_.add(hVar.L());
        }

        private void clearLsl() {
            this.lsl_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearLsl6() {
            this.lsl6_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureLsl6IsMutable() {
            A.i<String> iVar = this.lsl6_;
            if (iVar.isModifiable()) {
                return;
            }
            this.lsl6_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        private void ensureLslIsMutable() {
            A.i<String> iVar = this.lsl_;
            if (iVar.isModifiable()) {
                return;
            }
            this.lsl_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        public static TicketInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static TicketInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TicketInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static g0<TicketInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setLsl(int i, String str) {
            str.getClass();
            ensureLslIsMutable();
            this.lsl_.set(i, str);
        }

        private void setLsl6(int i, String str) {
            str.getClass();
            ensureLsl6IsMutable();
            this.lsl6_.set(i, str);
        }

        public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            GeneratedMessageLite.c cVar;
            int i = a.a[fVar.ordinal()];
            switch (i) {
                case 1:
                    return new TicketInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001Ț\u0002Ț", new Object[]{"lsl_", "lsl6_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    g0<TicketInfo> g0Var = PARSER;
                    if (g0Var != null) {
                        return g0Var;
                    }
                    synchronized (TicketInfo.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public String getLsl(int i) {
            return (String) this.lsl_.get(i);
        }

        public String getLsl6(int i) {
            return (String) this.lsl6_.get(i);
        }

        public com.google.protobuf.h getLsl6Bytes(int i) {
            return com.google.protobuf.h.p((String) this.lsl6_.get(i));
        }

        public int getLsl6Count() {
            return this.lsl6_.size();
        }

        public List<String> getLsl6List() {
            return this.lsl6_;
        }

        public com.google.protobuf.h getLslBytes(int i) {
            return com.google.protobuf.h.p((String) this.lsl_.get(i));
        }

        public int getLslCount() {
            return this.lsl_.size();
        }

        public List<String> getLslList() {
            return this.lsl_;
        }

        public static a newBuilder(TicketInfo ticketInfo) {
            return (a) DEFAULT_INSTANCE.createBuilder(ticketInfo);
        }

        public static TicketInfo parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TicketInfo parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
        }

        public static TicketInfo parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
        }

        public static TicketInfo parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
        }

        public static TicketInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TicketInfo parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
        }

        public static TicketInfo parseFrom(InputStream inputStream) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TicketInfo parseFrom(InputStream inputStream, p pVar) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TicketInfo parseFrom(com.google.protobuf.i iVar) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
        }

        public static TicketInfo parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
            return (TicketInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
        }
    }

    public static final class TrailerHighInfo extends GeneratedMessageLite<TrailerHighInfo, a> implements U {
        private static final TrailerHighInfo DEFAULT_INSTANCE;
        private static volatile g0<TrailerHighInfo> PARSER = null;
        public static final int VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER = 1;
        public static final int VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER = 2;
        private int videoTranscodingBitrate_;
        private int videoTranscodingResolution_;

        public static final class a extends GeneratedMessageLite.b<TrailerHighInfo, a> implements U {
            public a u(int i) {
                m();
                ((TrailerHighInfo) ((GeneratedMessageLite.b) this).D).setVideoTranscodingBitrate(i);
                return this;
            }

            public a v(int i) {
                m();
                ((TrailerHighInfo) ((GeneratedMessageLite.b) this).D).setVideoTranscodingResolution(i);
                return this;
            }

            public a() {
                super(TrailerHighInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            TrailerHighInfo trailerHighInfo = new TrailerHighInfo();
            DEFAULT_INSTANCE = trailerHighInfo;
            GeneratedMessageLite.registerDefaultInstance(TrailerHighInfo.class, trailerHighInfo);
        }

        private TrailerHighInfo() {
        }

        private void clearVideoTranscodingBitrate() {
            this.videoTranscodingBitrate_ = 0;
        }

        private void clearVideoTranscodingResolution() {
            this.videoTranscodingResolution_ = 0;
        }

        public static TrailerHighInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static TrailerHighInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TrailerHighInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static g0<TrailerHighInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoTranscodingBitrate(int i) {
            this.videoTranscodingBitrate_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoTranscodingResolution(int i) {
            this.videoTranscodingResolution_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            GeneratedMessageLite.c cVar;
            int i = a.a[fVar.ordinal()];
            switch (i) {
                case 1:
                    return new TrailerHighInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"videoTranscodingBitrate_", "videoTranscodingResolution_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    g0<TrailerHighInfo> g0Var = PARSER;
                    if (g0Var != null) {
                        return g0Var;
                    }
                    synchronized (TrailerHighInfo.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public int getVideoTranscodingBitrate() {
            return this.videoTranscodingBitrate_;
        }

        public int getVideoTranscodingResolution() {
            return this.videoTranscodingResolution_;
        }

        public static a newBuilder(TrailerHighInfo trailerHighInfo) {
            return (a) DEFAULT_INSTANCE.createBuilder(trailerHighInfo);
        }

        public static TrailerHighInfo parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TrailerHighInfo parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
        }

        public static TrailerHighInfo parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
        }

        public static TrailerHighInfo parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
        }

        public static TrailerHighInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TrailerHighInfo parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
        }

        public static TrailerHighInfo parseFrom(InputStream inputStream) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TrailerHighInfo parseFrom(InputStream inputStream, p pVar) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TrailerHighInfo parseFrom(com.google.protobuf.i iVar) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
        }

        public static TrailerHighInfo parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
            return (TrailerHighInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
        }
    }

    public static final class TrailerInfo extends GeneratedMessageLite<TrailerInfo, a> implements U {
        public static final int COMP_RATIO_FIELD_NUMBER = 3;
        public static final int COMP_RATIO_HD_FIELD_NUMBER = 5;
        public static final int CONCURRENT_DOWN_LIMIT_FIELD_NUMBER = 6;
        public static final int CONCURRENT_UP_LIMIT_FIELD_NUMBER = 7;
        public static final int CONTENT_EXPIRE_TIME_FIELD_NUMBER = 14;
        private static final TrailerInfo DEFAULT_INSTANCE;
        public static final int DOWN_CHECK_SIZE_FIELD_NUMBER = 9;
        public static final int MAX_RELAY_SIZE_FIELD_NUMBER = 8;
        private static volatile g0<TrailerInfo> PARSER = null;
        public static final int RESOLUTION_FIELD_NUMBER = 2;
        public static final int RESOLUTION_HD_FIELD_NUMBER = 4;
        public static final int TOKEN_EXPIRE_TIME_FIELD_NUMBER = 1;
        public static final int UP_MAX_SIZE_FIELD_NUMBER = 10;
        public static final int VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER = 12;
        public static final int VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER = 13;
        public static final int VIDEO_UP_MAX_SIZE_FIELD_NUMBER = 11;
        private int compRatioHd_;
        private int compRatio_;
        private int concurrentDownLimit_;
        private int concurrentUpLimit_;
        private int contentExpireTime_;
        private int downCheckSize_;
        private int maxRelaySize_;
        private int resolutionHd_;
        private int resolution_;
        private int tokenExpireTime_;
        private int upMaxSize_;
        private int videoTranscodingBitrate_;
        private int videoTranscodingResolution_;
        private int videoUpMaxSize_;

        public static final class a extends GeneratedMessageLite.b<TrailerInfo, a> implements U {
            public a B(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setMaxRelaySize(i);
                return this;
            }

            public a C(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setResolution(i);
                return this;
            }

            public a D(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setResolutionHd(i);
                return this;
            }

            public a E(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setTokenExpireTime(i);
                return this;
            }

            public a F(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setUpMaxSize(i);
                return this;
            }

            public a G(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setVideoTranscodingBitrate(i);
                return this;
            }

            public a H(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setVideoTranscodingResolution(i);
                return this;
            }

            public a I(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setVideoUpMaxSize(i);
                return this;
            }

            public a u(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setCompRatio(i);
                return this;
            }

            public a v(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setCompRatioHd(i);
                return this;
            }

            public a w(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setConcurrentDownLimit(i);
                return this;
            }

            public a x(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setConcurrentUpLimit(i);
                return this;
            }

            public a y(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setContentExpireTime(i);
                return this;
            }

            public a z(int i) {
                m();
                ((TrailerInfo) ((GeneratedMessageLite.b) this).D).setDownCheckSize(i);
                return this;
            }

            public a() {
                super(TrailerInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            TrailerInfo trailerInfo = new TrailerInfo();
            DEFAULT_INSTANCE = trailerInfo;
            GeneratedMessageLite.registerDefaultInstance(TrailerInfo.class, trailerInfo);
        }

        private TrailerInfo() {
        }

        private void clearCompRatio() {
            this.compRatio_ = 0;
        }

        private void clearCompRatioHd() {
            this.compRatioHd_ = 0;
        }

        private void clearConcurrentDownLimit() {
            this.concurrentDownLimit_ = 0;
        }

        private void clearConcurrentUpLimit() {
            this.concurrentUpLimit_ = 0;
        }

        private void clearContentExpireTime() {
            this.contentExpireTime_ = 0;
        }

        private void clearDownCheckSize() {
            this.downCheckSize_ = 0;
        }

        private void clearMaxRelaySize() {
            this.maxRelaySize_ = 0;
        }

        private void clearResolution() {
            this.resolution_ = 0;
        }

        private void clearResolutionHd() {
            this.resolutionHd_ = 0;
        }

        private void clearTokenExpireTime() {
            this.tokenExpireTime_ = 0;
        }

        private void clearUpMaxSize() {
            this.upMaxSize_ = 0;
        }

        private void clearVideoTranscodingBitrate() {
            this.videoTranscodingBitrate_ = 0;
        }

        private void clearVideoTranscodingResolution() {
            this.videoTranscodingResolution_ = 0;
        }

        private void clearVideoUpMaxSize() {
            this.videoUpMaxSize_ = 0;
        }

        public static TrailerInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static TrailerInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TrailerInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static g0<TrailerInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCompRatio(int i) {
            this.compRatio_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCompRatioHd(int i) {
            this.compRatioHd_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConcurrentDownLimit(int i) {
            this.concurrentDownLimit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConcurrentUpLimit(int i) {
            this.concurrentUpLimit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setContentExpireTime(int i) {
            this.contentExpireTime_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDownCheckSize(int i) {
            this.downCheckSize_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxRelaySize(int i) {
            this.maxRelaySize_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResolution(int i) {
            this.resolution_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResolutionHd(int i) {
            this.resolutionHd_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenExpireTime(int i) {
            this.tokenExpireTime_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpMaxSize(int i) {
            this.upMaxSize_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoTranscodingBitrate(int i) {
            this.videoTranscodingBitrate_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoTranscodingResolution(int i) {
            this.videoTranscodingResolution_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVideoUpMaxSize(int i) {
            this.videoUpMaxSize_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            GeneratedMessageLite.c cVar;
            switch (a.a[fVar.ordinal()]) {
                case 1:
                    return new TrailerInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b\u0004\t\u0004\n\u0004\u000b\u0004\f\u0004\r\u0004\u000e\u0004", new Object[]{"tokenExpireTime_", "resolution_", "compRatio_", "resolutionHd_", "compRatioHd_", "concurrentDownLimit_", "concurrentUpLimit_", "maxRelaySize_", "downCheckSize_", "upMaxSize_", "videoUpMaxSize_", "videoTranscodingBitrate_", "videoTranscodingResolution_", "contentExpireTime_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    g0<TrailerInfo> g0Var = PARSER;
                    if (g0Var != null) {
                        return g0Var;
                    }
                    synchronized (TrailerInfo.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return cVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public int getCompRatio() {
            return this.compRatio_;
        }

        public int getCompRatioHd() {
            return this.compRatioHd_;
        }

        public int getConcurrentDownLimit() {
            return this.concurrentDownLimit_;
        }

        public int getConcurrentUpLimit() {
            return this.concurrentUpLimit_;
        }

        public int getContentExpireTime() {
            return this.contentExpireTime_;
        }

        public int getDownCheckSize() {
            return this.downCheckSize_;
        }

        public int getMaxRelaySize() {
            return this.maxRelaySize_;
        }

        public int getResolution() {
            return this.resolution_;
        }

        public int getResolutionHd() {
            return this.resolutionHd_;
        }

        public int getTokenExpireTime() {
            return this.tokenExpireTime_;
        }

        public int getUpMaxSize() {
            return this.upMaxSize_;
        }

        public int getVideoTranscodingBitrate() {
            return this.videoTranscodingBitrate_;
        }

        public int getVideoTranscodingResolution() {
            return this.videoTranscodingResolution_;
        }

        public int getVideoUpMaxSize() {
            return this.videoUpMaxSize_;
        }

        public static a newBuilder(TrailerInfo trailerInfo) {
            return (a) DEFAULT_INSTANCE.createBuilder(trailerInfo);
        }

        public static TrailerInfo parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TrailerInfo parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
        }

        public static TrailerInfo parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
        }

        public static TrailerInfo parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
        }

        public static TrailerInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TrailerInfo parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
        }

        public static TrailerInfo parseFrom(InputStream inputStream) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TrailerInfo parseFrom(InputStream inputStream, p pVar) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
        }

        public static TrailerInfo parseFrom(com.google.protobuf.i iVar) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
        }

        public static TrailerInfo parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
            return (TrailerInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends GeneratedMessageLite.b<LocoGetConf, b> implements U {
        public b B(TrailerInfo trailerInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setTrailerInfo(trailerInfo);
            return this;
        }

        public b u(ConnInfo connInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setConnInfoForCellular(connInfo);
            return this;
        }

        public b v(ConnInfo connInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setConnInfoForWifi(connInfo);
            return this;
        }

        public b w(EtcInfo etcInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setEtc(etcInfo);
            return this;
        }

        public b x(int i) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setRevision(i);
            return this;
        }

        public b y(TicketInfo ticketInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setTicket(ticketInfo);
            return this;
        }

        public b z(TrailerHighInfo trailerHighInfo) {
            m();
            ((LocoGetConf) ((GeneratedMessageLite.b) this).D).setTrailerHighInfo(trailerHighInfo);
            return this;
        }

        public b() {
            super(LocoGetConf.DEFAULT_INSTANCE);
        }
    }

    static {
        LocoGetConf locoGetConf = new LocoGetConf();
        DEFAULT_INSTANCE = locoGetConf;
        GeneratedMessageLite.registerDefaultInstance(LocoGetConf.class, locoGetConf);
    }

    private LocoGetConf() {
    }

    private void clearConnInfoForCellular() {
        this.connInfoForCellular_ = null;
        this.bitField0_ &= -3;
    }

    private void clearConnInfoForWifi() {
        this.connInfoForWifi_ = null;
        this.bitField0_ &= -5;
    }

    private void clearEtc() {
        this.etc_ = null;
        this.bitField0_ &= -17;
    }

    private void clearRevision() {
        this.revision_ = 0;
    }

    private void clearTicket() {
        this.ticket_ = null;
        this.bitField0_ &= -2;
    }

    private void clearTrailerHighInfo() {
        this.trailerHighInfo_ = null;
        this.bitField0_ &= -33;
    }

    private void clearTrailerInfo() {
        this.trailerInfo_ = null;
        this.bitField0_ &= -9;
    }

    public static LocoGetConf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeConnInfoForCellular(ConnInfo connInfo) {
        connInfo.getClass();
        ConnInfo connInfo2 = this.connInfoForCellular_;
        if (connInfo2 == null || connInfo2 == ConnInfo.getDefaultInstance()) {
            this.connInfoForCellular_ = connInfo;
        } else {
            this.connInfoForCellular_ = (ConnInfo) ((ConnInfo.a) ConnInfo.newBuilder(this.connInfoForCellular_).r(connInfo)).k();
        }
        this.bitField0_ |= 2;
    }

    private void mergeConnInfoForWifi(ConnInfo connInfo) {
        connInfo.getClass();
        ConnInfo connInfo2 = this.connInfoForWifi_;
        if (connInfo2 == null || connInfo2 == ConnInfo.getDefaultInstance()) {
            this.connInfoForWifi_ = connInfo;
        } else {
            this.connInfoForWifi_ = (ConnInfo) ((ConnInfo.a) ConnInfo.newBuilder(this.connInfoForWifi_).r(connInfo)).k();
        }
        this.bitField0_ |= 4;
    }

    private void mergeEtc(EtcInfo etcInfo) {
        etcInfo.getClass();
        EtcInfo etcInfo2 = this.etc_;
        if (etcInfo2 == null || etcInfo2 == EtcInfo.getDefaultInstance()) {
            this.etc_ = etcInfo;
        } else {
            this.etc_ = (EtcInfo) ((EtcInfo.a) EtcInfo.newBuilder(this.etc_).r(etcInfo)).k();
        }
        this.bitField0_ |= 16;
    }

    private void mergeTicket(TicketInfo ticketInfo) {
        ticketInfo.getClass();
        TicketInfo ticketInfo2 = this.ticket_;
        if (ticketInfo2 == null || ticketInfo2 == TicketInfo.getDefaultInstance()) {
            this.ticket_ = ticketInfo;
        } else {
            this.ticket_ = (TicketInfo) ((TicketInfo.a) TicketInfo.newBuilder(this.ticket_).r(ticketInfo)).k();
        }
        this.bitField0_ |= 1;
    }

    private void mergeTrailerHighInfo(TrailerHighInfo trailerHighInfo) {
        trailerHighInfo.getClass();
        TrailerHighInfo trailerHighInfo2 = this.trailerHighInfo_;
        if (trailerHighInfo2 == null || trailerHighInfo2 == TrailerHighInfo.getDefaultInstance()) {
            this.trailerHighInfo_ = trailerHighInfo;
        } else {
            this.trailerHighInfo_ = (TrailerHighInfo) ((TrailerHighInfo.a) TrailerHighInfo.newBuilder(this.trailerHighInfo_).r(trailerHighInfo)).k();
        }
        this.bitField0_ |= 32;
    }

    private void mergeTrailerInfo(TrailerInfo trailerInfo) {
        trailerInfo.getClass();
        TrailerInfo trailerInfo2 = this.trailerInfo_;
        if (trailerInfo2 == null || trailerInfo2 == TrailerInfo.getDefaultInstance()) {
            this.trailerInfo_ = trailerInfo;
        } else {
            this.trailerInfo_ = (TrailerInfo) ((TrailerInfo.a) TrailerInfo.newBuilder(this.trailerInfo_).r(trailerInfo)).k();
        }
        this.bitField0_ |= 8;
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static LocoGetConf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoGetConf parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static g0<LocoGetConf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnInfoForCellular(ConnInfo connInfo) {
        connInfo.getClass();
        this.connInfoForCellular_ = connInfo;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnInfoForWifi(ConnInfo connInfo) {
        connInfo.getClass();
        this.connInfoForWifi_ = connInfo;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEtc(EtcInfo etcInfo) {
        etcInfo.getClass();
        this.etc_ = etcInfo;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRevision(int i) {
        this.revision_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicket(TicketInfo ticketInfo) {
        ticketInfo.getClass();
        this.ticket_ = ticketInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrailerHighInfo(TrailerHighInfo trailerHighInfo) {
        trailerHighInfo.getClass();
        this.trailerHighInfo_ = trailerHighInfo;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrailerInfo(TrailerInfo trailerInfo) {
        trailerInfo.getClass();
        this.trailerInfo_ = trailerInfo;
        this.bitField0_ |= 8;
    }

    public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        GeneratedMessageLite.c cVar;
        int i = a.a[fVar.ordinal()];
        switch (i) {
            case 1:
                return new LocoGetConf();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003\u0006ဉ\u0004\u0007ဉ\u0005", new Object[]{"bitField0_", "revision_", "ticket_", "connInfoForCellular_", "connInfoForWifi_", "trailerInfo_", "etc_", "trailerHighInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                g0<LocoGetConf> g0Var = PARSER;
                if (g0Var != null) {
                    return g0Var;
                }
                synchronized (LocoGetConf.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                            PARSER = cVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public ConnInfo getConnInfoForCellular() {
        ConnInfo connInfo = this.connInfoForCellular_;
        return connInfo == null ? ConnInfo.getDefaultInstance() : connInfo;
    }

    public ConnInfo getConnInfoForWifi() {
        ConnInfo connInfo = this.connInfoForWifi_;
        return connInfo == null ? ConnInfo.getDefaultInstance() : connInfo;
    }

    public EtcInfo getEtc() {
        EtcInfo etcInfo = this.etc_;
        return etcInfo == null ? EtcInfo.getDefaultInstance() : etcInfo;
    }

    public int getRevision() {
        return this.revision_;
    }

    public TicketInfo getTicket() {
        TicketInfo ticketInfo = this.ticket_;
        return ticketInfo == null ? TicketInfo.getDefaultInstance() : ticketInfo;
    }

    public TrailerHighInfo getTrailerHighInfo() {
        TrailerHighInfo trailerHighInfo = this.trailerHighInfo_;
        return trailerHighInfo == null ? TrailerHighInfo.getDefaultInstance() : trailerHighInfo;
    }

    public TrailerInfo getTrailerInfo() {
        TrailerInfo trailerInfo = this.trailerInfo_;
        return trailerInfo == null ? TrailerInfo.getDefaultInstance() : trailerInfo;
    }

    public boolean hasConnInfoForCellular() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasConnInfoForWifi() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean hasEtc() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean hasTicket() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasTrailerHighInfo() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean hasTrailerInfo() {
        return (this.bitField0_ & 8) != 0;
    }

    public static b newBuilder(LocoGetConf locoGetConf) {
        return (b) DEFAULT_INSTANCE.createBuilder(locoGetConf);
    }

    public static LocoGetConf parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoGetConf parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
    }

    public static LocoGetConf parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
    }

    public static LocoGetConf parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static LocoGetConf parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocoGetConf parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
    }

    public static LocoGetConf parseFrom(InputStream inputStream) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoGetConf parseFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoGetConf parseFrom(com.google.protobuf.i iVar) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
    }

    public static LocoGetConf parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
        return (LocoGetConf) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
    }
}
