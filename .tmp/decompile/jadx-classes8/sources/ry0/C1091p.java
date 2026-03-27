package ry0;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC1076a;

/* JADX INFO: renamed from: Ur.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SmileyResources.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, d2 = {"LUr/p;", "LUr/a$c;", "", "", "smilies", "", "smileyResIds", "<init>", "([Ljava/lang/String;[I)V", "smiley", "", "b", "(Ljava/lang/String;)I", "Ljava/util/HashMap;", "a", "Ljava/util/HashMap;", "mSmileyToRes", "LUr/a$g;", "LUr/a$g;", "()LUr/a$g;", "smileys", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1091p implements AbstractC1076a.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<String, Integer> mSmileyToRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AbstractC1076a.g smileys;

    public C1091p(String[] strArr, int[] iArr) {
        Intrinsics.j(strArr, "smilies");
        Intrinsics.j(iArr, "smileyResIds");
        this.mSmileyToRes = new HashMap<>();
        this.smileys = new AbstractC1076a.g(null, 1, null);
        IntIterator it = ArraysKt___ArraysKt.C0(strArr).iterator();
        while (it.hasNext()) {
            int iA = it.a();
            AbstractC1076a.g.INSTANCE.a(getSmileys(), strArr[iA], "");
            this.mSmileyToRes.put(strArr[iA], Integer.valueOf(iArr[iA]));
        }
    }

    @Override // ry0.AbstractC1076a.c
    /* JADX INFO: renamed from: a, reason: from getter */
    public AbstractC1076a.g getSmileys() {
        return this.smileys;
    }

    public final int b(String smiley) {
        Intrinsics.j(smiley, "smiley");
        Integer num = this.mSmileyToRes.get(smiley);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
