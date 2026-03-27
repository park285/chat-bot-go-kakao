package vq;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaPickerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"", "Lvq/a;", "type", "", "a", "(Ljava/util/List;Lvq/a;)Z", "b", "(Ljava/util/List;)Z", "d", "c", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3304b {
    public static final boolean a(List<? extends EnumC3303a> list, EnumC3303a enumC3303a) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(enumC3303a, "type");
        return list.contains(enumC3303a);
    }

    public static final boolean b(List<? extends EnumC3303a> list) {
        Intrinsics.j(list, "<this>");
        return list.containsAll(CollectionsKt.listOf(new EnumC3303a[]{EnumC3303a.IMAGE, EnumC3303a.VIDEO}));
    }

    public static final boolean c(List<? extends EnumC3303a> list) {
        Intrinsics.j(list, "<this>");
        return list.size() == 1 && list.get(0) == EnumC3303a.IMAGE;
    }

    public static final boolean d(List<? extends EnumC3303a> list) {
        Intrinsics.j(list, "<this>");
        return list.size() == 1 && list.get(0) == EnumC3303a.VIDEO;
    }
}
