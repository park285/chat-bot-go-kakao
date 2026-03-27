package ry0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import t5.b;
import z5.g;

/* JADX INFO: renamed from: Yr.A, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Databases.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "startVersion", "endVersion", "Lkotlin/Function1;", "Lz5/g;", "", "Lkotlin/ExtensionFunctionType;", "migrate", "Lt5/b;", "a", "(IILkotlin/jvm/functions/Function1;)Lt5/b;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1400A {

    /* JADX INFO: renamed from: Yr.A$a */
    /* JADX INFO: compiled from: Databases.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Yr/A$a", "Lt5/b;", "Lz5/g;", "database", "", "a", "(Lz5/g;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends b {
        public final /* synthetic */ Function1<g, Unit> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, Function1<? super g, Unit> function1) {
            super(i, i2);
            this.c = function1;
        }

        public void a(g database) {
            Intrinsics.j(database, "database");
            this.c.invoke(database);
        }
    }

    public static final b a(int i, int i2, Function1<? super g, Unit> function1) {
        Intrinsics.j(function1, "migrate");
        return new a(i, i2, function1);
    }
}
