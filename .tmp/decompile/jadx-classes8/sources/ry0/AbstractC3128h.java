package ry0;

import com.kakao.talk.featureconfig.model.ExpiringMediaConfig;
import com.kakao.talk.featureconfig.model.RecordingConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import ry0.InterfaceC3123c;

/* JADX INFO: renamed from: rA.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FeatureConfigType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u000b\rB'\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"LrA/h;", "LrA/c;", "T", "", "", "name", "Lkotlinx/serialization/KSerializer;", "serializer", "default", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;LrA/c;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lkotlinx/serialization/KSerializer;", "c", "()Lkotlinx/serialization/KSerializer;", "LrA/c;", "()LrA/c;", "LrA/h$a;", "LrA/h$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3128h<T extends InterfaceC3123c> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final KSerializer<T> serializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final T default;

    /* JADX INFO: renamed from: rA.h$a */
    /* JADX INFO: compiled from: FeatureConfigType.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LrA/h$a;", "LrA/h;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a extends AbstractC3128h<ExpiringMediaConfig> {
        public static final a d = new a();

        public a() {
            super("MEDIA_EXPIRATION", com.kakao.talk.featureconfig.model.a.a, ExpiringMediaConfig.INSTANCE.a(), null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -237756009;
        }

        public String toString() {
            return "MediaExpiration";
        }
    }

    /* JADX INFO: renamed from: rA.h$b */
    /* JADX INFO: compiled from: FeatureConfigType.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LrA/h$b;", "LrA/h;", "Lcom/kakao/talk/featureconfig/model/RecordingConfig;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b extends AbstractC3128h<RecordingConfig> {
        public static final b d = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            RecordingConfig.Companion companion = RecordingConfig.INSTANCE;
            super("RECORDING", companion.serializer(), companion.a(), null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -241282859;
        }

        public String toString() {
            return "Recording";
        }
    }

    public /* synthetic */ AbstractC3128h(String str, KSerializer kSerializer, InterfaceC3123c interfaceC3123c, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kSerializer, interfaceC3123c);
    }

    public final T a() {
        return this.default;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final KSerializer<T> c() {
        return this.serializer;
    }

    public AbstractC3128h(String str, KSerializer<T> kSerializer, T t) {
        this.name = str;
        this.serializer = kSerializer;
        this.default = t;
    }
}
