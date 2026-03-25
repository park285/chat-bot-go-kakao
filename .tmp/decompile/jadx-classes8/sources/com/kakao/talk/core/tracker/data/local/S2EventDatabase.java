package com.kakao.talk.core.tracker.data.local;

import Kp.b;
import Kp.c;
import android.content.Context;
import com.kakao.talk.core.tracker.data.local.S2EventDatabase;
import fr.InterfaceC2517a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s5.r;
import s5.s;

/* JADX INFO: compiled from: S2EventDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/tracker/data/local/S2EventDatabase;", "Ls5/s;", "<init>", "()V", "Lfr/a;", "P", "()Lfr/a;", "o", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class S2EventDatabase extends s {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy<S2EventDatabase> p = LazyKt__LazyJVMKt.b(new Function0() { // from class: fr.c
        public final Object invoke() {
            return S2EventDatabase.O();
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.core.tracker.data.local.S2EventDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: S2EventDatabase.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\r\u001a\u00020\u00068GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/tracker/data/local/S2EventDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/tracker/data/local/S2EventDatabase;", "b", "(Landroid/content/Context;)Lcom/kakao/talk/core/tracker/data/local/S2EventDatabase;", "instance$delegate", "Lkotlin/Lazy;", "c", "()Lcom/kakao/talk/core/tracker/data/local/S2EventDatabase;", "instance", "", "DATABASE_NAME", "Ljava/lang/String;", "", "DATABASE_VERSION", "I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final S2EventDatabase b(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            return (S2EventDatabase) r.a(applicationContext, S2EventDatabase.class, "s2event_database.db").d();
        }

        public final S2EventDatabase c() {
            return (S2EventDatabase) S2EventDatabase.p.getValue();
        }

        public Companion() {
        }
    }

    public static final S2EventDatabase O() {
        return INSTANCE.b(c.b(b.a));
    }

    public abstract InterfaceC2517a P();
}
