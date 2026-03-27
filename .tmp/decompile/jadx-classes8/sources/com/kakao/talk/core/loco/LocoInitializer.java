package com.kakao.talk.core.loco;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1289I;

/* JADX INFO: compiled from: LocoInitializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/core/loco/LocoInitializer;", "LB5/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocoInitializer implements B5.b<Unit> {
    public /* bridge */ /* synthetic */ Object create(Context context) {
        m42create(context);
        return Unit.a;
    }

    public List<Class<? extends B5.b<?>>> dependencies() {
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m42create(Context context) {
        Intrinsics.j(context, "context");
        new b(context);
        g50.a.a.c(new C1289I(false, null, null, 7, null));
    }
}
