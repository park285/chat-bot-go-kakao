package Jp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactFromOs.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJp/a;", "LQA/b;", "a", "(LJp/a;)LQA/b;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final QA.b a(a aVar) {
        Intrinsics.j(aVar, "<this>");
        return new QA.b(aVar.getPhoneNumber(), aVar.getRawPhoneNumber(), aVar.getName(), aVar.getPhoneticName());
    }
}
