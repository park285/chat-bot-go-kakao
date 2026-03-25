package com.kakao.talk.bubble.alimtalk.model;

import My0.d;
import My0.g;
import My0.o;
import Qy0.T0;
import Ry0.f;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: AlimtalkContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@d
@f(discriminator = "type")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "", "<init>", "()V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
public abstract class AlimtalkContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy<KSerializer<Object>> a = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Lm.a
        public final Object invoke() {
            return AlimtalkContent.b();
        }
    });

    /* JADX INFO: compiled from: AlimtalkContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) AlimtalkContent.a.getValue();
        }

        public final KSerializer<AlimtalkContent> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AlimtalkContent() {
    }

    public static final /* synthetic */ KSerializer b() {
        return new g(Reflection.c(AlimtalkContent.class), new Annotation[]{new f("type") { // from class: com.kakao.talk.bubble.alimtalk.model.AlimtalkContent.Companion.a
            public final /* synthetic */ String a;

            {
                Intrinsics.j(str, "discriminator");
                this.a = str;
            }

            public final /* synthetic */ Class annotationType() {
                return f.class;
            }

            public final /* synthetic */ String discriminator() {
                return this.a;
            }

            public final boolean equals(Object obj) {
                return (obj instanceof f) && Intrinsics.e(discriminator(), ((f) obj).discriminator());
            }

            public final int hashCode() {
                return this.a.hashCode() ^ 707790692;
            }

            public final String toString() {
                return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=" + this.a + ")";
            }
        }});
    }

    public abstract String d();

    public abstract boolean e();

    public /* synthetic */ AlimtalkContent(int i, T0 t0) {
    }

    @JvmStatic
    public static final /* synthetic */ void f(AlimtalkContent self, Py0.d output, SerialDescriptor serialDesc) {
    }
}
