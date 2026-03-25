package com.kakao.talk.core.loco.model.proto;

import com.google.protobuf.B0;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.L;
import com.google.protobuf.M;
import com.google.protobuf.U;
import com.google.protobuf.g0;
import com.google.protobuf.p;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class LocoGetConfStore extends GeneratedMessageLite<LocoGetConfStore, b> implements U {
    public static final int CONFIGURATIONS_FIELD_NUMBER = 1;
    private static final LocoGetConfStore DEFAULT_INSTANCE;
    public static final int LAST_CHECK_IN_ROTATE_ATTEMPT_FIELD_NUMBER = 2;
    private static volatile g0<LocoGetConfStore> PARSER;
    private M<String, LocoGetConf> configurations_ = M.g();
    private M<String, LocoLastCheckInRotateAttempt> lastCheckInRotateAttempt_ = M.g();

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

    public static final class b extends GeneratedMessageLite.b<LocoGetConfStore, b> implements U {
        public Map<String, LocoGetConf> u() {
            return Collections.unmodifiableMap(((LocoGetConfStore) ((GeneratedMessageLite.b) this).D).getConfigurationsMap());
        }

        public Map<String, LocoLastCheckInRotateAttempt> v() {
            return Collections.unmodifiableMap(((LocoGetConfStore) ((GeneratedMessageLite.b) this).D).getLastCheckInRotateAttemptMap());
        }

        public b w(String str, LocoGetConf locoGetConf) {
            str.getClass();
            locoGetConf.getClass();
            m();
            ((LocoGetConfStore) ((GeneratedMessageLite.b) this).D).getMutableConfigurationsMap().put(str, locoGetConf);
            return this;
        }

        public b x(String str, LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt) {
            str.getClass();
            locoLastCheckInRotateAttempt.getClass();
            m();
            ((LocoGetConfStore) ((GeneratedMessageLite.b) this).D).getMutableLastCheckInRotateAttemptMap().put(str, locoLastCheckInRotateAttempt);
            return this;
        }

        public b y(String str) {
            str.getClass();
            m();
            ((LocoGetConfStore) ((GeneratedMessageLite.b) this).D).getMutableLastCheckInRotateAttemptMap().remove(str);
            return this;
        }

        public b() {
            super(LocoGetConfStore.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final L<String, LocoGetConf> a = L.d(B0.b.STRING, "", B0.b.MESSAGE, LocoGetConf.getDefaultInstance());
    }

    public static final class d {
        public static final L<String, LocoLastCheckInRotateAttempt> a = L.d(B0.b.STRING, "", B0.b.MESSAGE, LocoLastCheckInRotateAttempt.getDefaultInstance());
    }

    static {
        LocoGetConfStore locoGetConfStore = new LocoGetConfStore();
        DEFAULT_INSTANCE = locoGetConfStore;
        GeneratedMessageLite.registerDefaultInstance(LocoGetConfStore.class, locoGetConfStore);
    }

    private LocoGetConfStore() {
    }

    public static LocoGetConfStore getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, LocoGetConf> getMutableConfigurationsMap() {
        return internalGetMutableConfigurations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, LocoLastCheckInRotateAttempt> getMutableLastCheckInRotateAttemptMap() {
        return internalGetMutableLastCheckInRotateAttempt();
    }

    private M<String, LocoGetConf> internalGetConfigurations() {
        return this.configurations_;
    }

    private M<String, LocoLastCheckInRotateAttempt> internalGetLastCheckInRotateAttempt() {
        return this.lastCheckInRotateAttempt_;
    }

    private M<String, LocoGetConf> internalGetMutableConfigurations() {
        if (!this.configurations_.m()) {
            this.configurations_ = this.configurations_.p();
        }
        return this.configurations_;
    }

    private M<String, LocoLastCheckInRotateAttempt> internalGetMutableLastCheckInRotateAttempt() {
        if (!this.lastCheckInRotateAttempt_.m()) {
            this.lastCheckInRotateAttempt_ = this.lastCheckInRotateAttempt_.p();
        }
        return this.lastCheckInRotateAttempt_;
    }

    public static b newBuilder() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static LocoGetConfStore parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoGetConfStore parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static g0<LocoGetConfStore> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public boolean containsConfigurations(String str) {
        str.getClass();
        return internalGetConfigurations().containsKey(str);
    }

    public boolean containsLastCheckInRotateAttempt(String str) {
        str.getClass();
        return internalGetLastCheckInRotateAttempt().containsKey(str);
    }

    public final Object dynamicMethod(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        GeneratedMessageLite.c cVar;
        int i = a.a[fVar.ordinal()];
        switch (i) {
            case 1:
                return new LocoGetConfStore();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0002\u0000\u0000\u00012\u00022", new Object[]{"configurations_", c.a, "lastCheckInRotateAttempt_", d.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                g0<LocoGetConfStore> g0Var = PARSER;
                if (g0Var != null) {
                    return g0Var;
                }
                synchronized (LocoGetConfStore.class) {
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

    @Deprecated
    public Map<String, LocoGetConf> getConfigurations() {
        return getConfigurationsMap();
    }

    public int getConfigurationsCount() {
        return internalGetConfigurations().size();
    }

    public Map<String, LocoGetConf> getConfigurationsMap() {
        return Collections.unmodifiableMap(internalGetConfigurations());
    }

    public LocoGetConf getConfigurationsOrDefault(String str, LocoGetConf locoGetConf) {
        str.getClass();
        M<String, LocoGetConf> mInternalGetConfigurations = internalGetConfigurations();
        return mInternalGetConfigurations.containsKey(str) ? (LocoGetConf) mInternalGetConfigurations.get(str) : locoGetConf;
    }

    public LocoGetConf getConfigurationsOrThrow(String str) {
        str.getClass();
        M<String, LocoGetConf> mInternalGetConfigurations = internalGetConfigurations();
        if (mInternalGetConfigurations.containsKey(str)) {
            return (LocoGetConf) mInternalGetConfigurations.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public Map<String, LocoLastCheckInRotateAttempt> getLastCheckInRotateAttempt() {
        return getLastCheckInRotateAttemptMap();
    }

    public int getLastCheckInRotateAttemptCount() {
        return internalGetLastCheckInRotateAttempt().size();
    }

    public Map<String, LocoLastCheckInRotateAttempt> getLastCheckInRotateAttemptMap() {
        return Collections.unmodifiableMap(internalGetLastCheckInRotateAttempt());
    }

    public LocoLastCheckInRotateAttempt getLastCheckInRotateAttemptOrDefault(String str, LocoLastCheckInRotateAttempt locoLastCheckInRotateAttempt) {
        str.getClass();
        M<String, LocoLastCheckInRotateAttempt> mInternalGetLastCheckInRotateAttempt = internalGetLastCheckInRotateAttempt();
        return mInternalGetLastCheckInRotateAttempt.containsKey(str) ? (LocoLastCheckInRotateAttempt) mInternalGetLastCheckInRotateAttempt.get(str) : locoLastCheckInRotateAttempt;
    }

    public LocoLastCheckInRotateAttempt getLastCheckInRotateAttemptOrThrow(String str) {
        str.getClass();
        M<String, LocoLastCheckInRotateAttempt> mInternalGetLastCheckInRotateAttempt = internalGetLastCheckInRotateAttempt();
        if (mInternalGetLastCheckInRotateAttempt.containsKey(str)) {
            return (LocoLastCheckInRotateAttempt) mInternalGetLastCheckInRotateAttempt.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static b newBuilder(LocoGetConfStore locoGetConfStore) {
        return (b) DEFAULT_INSTANCE.createBuilder(locoGetConfStore);
    }

    public static LocoGetConfStore parseDelimitedFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoGetConfStore parseFrom(ByteBuffer byteBuffer, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, pVar);
    }

    public static LocoGetConfStore parseFrom(com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar);
    }

    public static LocoGetConfStore parseFrom(com.google.protobuf.h hVar, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static LocoGetConfStore parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocoGetConfStore parseFrom(byte[] bArr, p pVar) throws InvalidProtocolBufferException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, pVar);
    }

    public static LocoGetConfStore parseFrom(InputStream inputStream) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocoGetConfStore parseFrom(InputStream inputStream, p pVar) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, pVar);
    }

    public static LocoGetConfStore parseFrom(com.google.protobuf.i iVar) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
    }

    public static LocoGetConfStore parseFrom(com.google.protobuf.i iVar, p pVar) throws IOException {
        return (LocoGetConfStore) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, pVar);
    }
}
