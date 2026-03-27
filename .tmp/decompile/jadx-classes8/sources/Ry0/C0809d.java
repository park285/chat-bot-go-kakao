package Ry0;

import Op.c;
import Ry0.b;
import Ry0.e;
import Ry0.k;
import Ry0.w;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import com.kakao.talk.bubble.alimtalk.model.content.BasicContent;
import com.kakao.talk.bubble.alimtalk.model.content.UnknownContent;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElement;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: Nm.d, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\"\u0017\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0002¨\u0006\u0013"}, d2 = {"LRy0/b;", "d", "()LRy0/b;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "e", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "", "attachment", "c", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;", "type", "", "f", "(Ljava/lang/String;Lcom/kakao/talk/bubble/alimtalk/AlimtalkType;)V", "a", "LRy0/b;", "getJson", "json", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C0809d {
    public static final b a = w.b((b) null, new Function1() { // from class: Nm.c
        public final Object invoke(Object obj) {
            return C0809d.b((e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: Nm.d$a */
    /* JADX INFO: compiled from: AlimtalkUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AlimtalkType.values().length];
            try {
                iArr[AlimtalkType.OMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final Unit b(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(AlimtalkContent.class), (KSerializer) null);
        bVar.c(Reflection.c(BasicContent.class), BasicContent.INSTANCE.serializer());
        bVar.c(Reflection.c(UnknownContent.class), UnknownContent.INSTANCE.serializer());
        bVar.a(eVar2);
        eVar.n(eVar2.h());
        eVar.f("type");
        eVar.j(true);
        eVar.g(true);
        eVar.k(true);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.IllegalAttachmentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.log.noncrash.OmittedAttachmentException */
    public static final AlimtalkAttachment c(String str) throws IllegalAttachmentException {
        AlimtalkAttachment alimtalkAttachmentE;
        Exception e;
        Intrinsics.j(str, "attachment");
        AlimtalkAttachment alimtalkAttachmentE2 = e();
        try {
            b bVarD = d();
            bVarD.a();
            alimtalkAttachmentE = (AlimtalkAttachment) bVarD.c(AlimtalkAttachment.INSTANCE.serializer(), str);
        } catch (UnsupportedVersionException unused) {
        } catch (OmittedAttachmentException unused2) {
        } catch (Exception e2) {
            alimtalkAttachmentE = alimtalkAttachmentE2;
            e = e2;
        }
        try {
            alimtalkAttachmentE.d();
            return alimtalkAttachmentE;
        } catch (UnsupportedVersionException unused3) {
            alimtalkAttachmentE2 = alimtalkAttachmentE;
            AlimtalkInfo alimtalkInfoC = alimtalkAttachmentE2.getInfo();
            if (alimtalkInfoC != null) {
                alimtalkInfoC.q(AlimtalkType.UPDATE.getType());
            }
            return alimtalkAttachmentE2;
        } catch (Exception e3) {
            e = e3;
            if (!(e instanceof IllegalAttachmentException)) {
                alimtalkAttachmentE = e();
            }
            AlimtalkInfo alimtalkInfoC2 = alimtalkAttachmentE.getInfo();
            if (alimtalkInfoC2 != null) {
                alimtalkInfoC2.q(AlimtalkType.ILLEGAL.getType());
            }
            if (StringsKt__StringsKt.z0(str)) {
                return alimtalkAttachmentE;
            }
            f(str, AlimtalkType.ILLEGAL);
            return alimtalkAttachmentE;
        } catch (OmittedAttachmentException unused4) {
            alimtalkAttachmentE2 = alimtalkAttachmentE;
            AlimtalkInfo alimtalkInfoC3 = alimtalkAttachmentE2.getInfo();
            if (alimtalkInfoC3 != null) {
                alimtalkInfoC3.q(AlimtalkType.OMIT.getType());
            }
            if (!StringsKt__StringsKt.z0(str)) {
                f(str, AlimtalkType.OMIT);
            }
            return alimtalkAttachmentE2;
        }
    }

    public static final b d() {
        return a;
    }

    public static final AlimtalkAttachment e() {
        return new AlimtalkAttachment(null, new AlimtalkInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, (Link) null, (AlimtalkHeader) null, 32767, (DefaultConstructorMarker) null), null);
    }

    public static final void f(String str, AlimtalkType alimtalkType) {
        String message;
        Intrinsics.j(str, "attachment");
        Intrinsics.j(alimtalkType, "type");
        try {
            JsonElement jsonElement = (JsonElement) k.o(b.d.h(str)).get("P");
            message = jsonElement != null ? jsonElement.toString() : null;
        } catch (Exception e) {
            message = e.getMessage();
        }
        InterfaceC1569i.a.a(C1560c.a, a.a[alimtalkType.ordinal()] == 1 ? new OmittedAttachmentException(c.Alimtalk.getValue(), message, (String) null) : new IllegalAttachmentException(c.Alimtalk.getValue(), message), null, 2, null);
    }
}
