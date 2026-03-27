package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.U;
import com.google.protobuf.g0;
import com.google.protobuf.p;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class LocoLastCheckInRotateAttempt extends GeneratedMessageLite<LocoLastCheckInRotateAttempt, b> implements U {
    public static final int CELLULAR_IPV4_FIELD_NUMBER = 2;
    public static final int CELLULAR_IPV6_FIELD_NUMBER = 1;
    private static final LocoLastCheckInRotateAttempt DEFAULT_INSTANCE;
    private static volatile g0<LocoLastCheckInRotateAttempt> PARSER = null;
    public static final int WIFI_FIELD_NUMBER = 3;
    private int cellularIpv4_;
    private int cellularIpv6_;
    private int wifi_;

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

    public static final class b extends GeneratedMessageLite.b<LocoLastCheckInRotateAttempt, b> implements U {
        public b u(int i) {
            m();
            ((LocoLastCheckInRotateAttempt) ((GeneratedMessageLite.b) this).D).setCellularIpv4(i);
            return this;
        }

        public b v(int i) {
            m();
            ((LocoLastCheckInRotateAttempt) ((GeneratedMessageLite.b) this).D).setCellularIpv6(i);
            return this;
        }

        public b w(int i) {
            m();
            ((LocoLastCheckInRotateAttempt) ((GeneratedMessageLite.b) this).D).setWifi(i);
            return this;
        }

        public b() {
            super(LocoLastCheckInRotateAttempt.DEFAULT_INSTANCE);
        }
    }

    static {
        LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt = new LocoLastCheckInRotateAttempt();
        DEFAULT_INSTANCE = locoLastCheckInRotateAttempt;
        GeneratedMessageLite.registerDefaultInstance(LocoLastCheckInRotateAttempt.class, locoLastCheckInRotateAttempt);
    }

    private LocoLastCheckInRotateAttempt() {
    }

    private void clearCellularIpv4() {
        this.cellularIpv4_ = 0;
    }

    private void clearCellularIpv6() {
        this.cellularIpv6_ = 0;
    }

    private void clearWifi() {
        this.wifi_ = 0;
    }

    public static LocoLastCheckInRotateAttempt getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static LocoLastCheckInRotateAttempt parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static g0<LocoLastCheckInRotateAttempt> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCellularIpv4(int i) {
        this.cellularIpv4_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCellularIpv6(int i) {
        this.cellularIpv6_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWifi(int i) {
        this.wifi_ = i;
    }

    public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        GeneratedMessageLite.c cVar;
        int i = a.a[fVar.ordinal()];
        switch (i) {
            case 1:
                return new LocoLastCheckInRotateAttempt();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"cellularIpv6_", "cellularIpv4_", "wifi_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                g0<LocoLastCheckInRotateAttempt> g0Var = PARSER;
                if (g0Var != null) {
                    return g0Var;
                }
                synchronized (LocoLastCheckInRotateAttempt.class) {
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

    public int getCellularIpv4() {
        return this.cellularIpv4_;
    }

    public int getCellularIpv6() {
        return this.cellularIpv6_;
    }

    public int getWifi() {
        return this.wifi_;
    }

    public static b newBuilder(LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt) {
        return (b) DEFAULT_INSTANCE.createBuilder(locoLastCheckInRotateAttempt);
    }

    public static LocoLastCheckInRotateAttempt parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(InputStream inputStream) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(com.google.protobuf.i iVar) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
    }

    public static LocoLastCheckInRotateAttempt parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
        return (LocoLastCheckInRotateAttempt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
    }
}
