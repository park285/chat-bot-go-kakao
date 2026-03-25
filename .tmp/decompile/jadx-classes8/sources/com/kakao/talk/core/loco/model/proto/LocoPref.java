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
public final class LocoPref extends GeneratedMessageLite<LocoPref, b> implements U {
    public static final int ALLOW_CONNECTION_FIELD_NUMBER = 2;
    public static final int BOOKING_REQUIRED_FIELD_NUMBER = 1;
    private static final LocoPref DEFAULT_INSTANCE;
    private static volatile g0<LocoPref> PARSER;
    private boolean allowConnection_;
    private int bitField0_;
    private boolean bookingRequired_;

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

    public static final class b extends GeneratedMessageLite.b<LocoPref, b> implements U {
        public b u(boolean z) {
            m();
            ((LocoPref) ((GeneratedMessageLite.b) this).D).setBookingRequired(z);
            return this;
        }

        public b() {
            super(LocoPref.DEFAULT_INSTANCE);
        }
    }

    static {
        LocoPref locoPref = new LocoPref();
        DEFAULT_INSTANCE = locoPref;
        GeneratedMessageLite.registerDefaultInstance(LocoPref.class, locoPref);
    }

    private LocoPref() {
    }

    private void clearAllowConnection() {
        this.bitField0_ &= -2;
        this.allowConnection_ = false;
    }

    private void clearBookingRequired() {
        this.bookingRequired_ = false;
    }

    public static LocoPref getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static LocoPref parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoPref parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static g0<LocoPref> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setAllowConnection(boolean z) {
        this.bitField0_ |= 1;
        this.allowConnection_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBookingRequired(boolean z) {
        this.bookingRequired_ = z;
    }

    public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        GeneratedMessageLite.c cVar;
        int i = a.a[fVar.ordinal()];
        switch (i) {
            case 1:
                return new LocoPref();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002ဇ\u0000", new Object[]{"bitField0_", "bookingRequired_", "allowConnection_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                g0<LocoPref> g0Var = PARSER;
                if (g0Var != null) {
                    return g0Var;
                }
                synchronized (LocoPref.class) {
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

    public boolean getAllowConnection() {
        return this.allowConnection_;
    }

    public boolean getBookingRequired() {
        return this.bookingRequired_;
    }

    public boolean hasAllowConnection() {
        return (this.bitField0_ & 1) != 0;
    }

    public static b newBuilder(LocoPref locoPref) {
        return (b) DEFAULT_INSTANCE.createBuilder(locoPref);
    }

    public static LocoPref parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoPref parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
    }

    public static LocoPref parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
    }

    public static LocoPref parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static LocoPref parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocoPref parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
    }

    public static LocoPref parseFrom(InputStream inputStream) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoPref parseFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoPref parseFrom(com.google.protobuf.i iVar) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
    }

    public static LocoPref parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
        return (LocoPref) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
    }
}
