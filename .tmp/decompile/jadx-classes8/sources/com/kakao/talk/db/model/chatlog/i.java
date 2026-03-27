package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.application.App;
import com.kakao.talk.db.model.chatlog.i;
import com.kakao.talk.model.kakaolink.KakaoLinkSpec;
import com.kakao.talk.model.kakaolink.b;
import java.util.Iterator;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.C2544e;

/* JADX INFO: compiled from: LinkChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0006R(\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u001b\u0010\u001e\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001d\u0010\u000fR\u0014\u0010 \u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0006R\u0014\u0010\"\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0006¨\u0006#"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/i;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "p", "z2", "Ljp/a;", "chatRoomType", "", "Q1", "(Ljp/a;)Z", "x2", "()Z", "E2", "LoM/e;", "value", "i2", "LoM/e;", "y2", "()LoM/e;", "kakaoLinkAttachment", "Ljava/lang/String;", "textMessage", "Lkotlin/Lazy;", "A2", "isForwardable", "C2", "isKakaoVerified", "i1", "notifyReceiveKey", "M0", "clipBoardText", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class i extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public oM.e kakaoLinkAttachment;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public String textMessage;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final Lazy isForwardable = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.f0
        public final Object invoke() {
            return Boolean.valueOf(i.B2(this.C));
        }
    });

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public final Lazy isKakaoVerified = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.g0
        public final Object invoke() {
            return Boolean.valueOf(i.D2(this.C));
        }
    });

    public static final boolean B2(i iVar) {
        try {
            String attachment = iVar.getAttachment();
            if (attachment != null && !StringsKt__StringsKt.z0(attachment)) {
                JSONObject jSONObject = new JSONObject(attachment);
                C2544e.a aVar = C2544e.a.forwardable;
                if (jSONObject.has(aVar.getRawSymbol())) {
                    return Boolean.valueOf(jSONObject.getString(aVar.getRawSymbol())).booleanValue();
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean D2(i iVar) {
        try {
            String attachment = iVar.getAttachment();
            if (attachment != null && !StringsKt__StringsKt.z0(attachment)) {
                JSONObject jSONObject = new JSONObject(attachment);
                C2544e.a aVar = C2544e.a.kakaoverified;
                if (jSONObject.has(aVar.getRawSymbol())) {
                    return Boolean.valueOf(jSONObject.getString(aVar.getRawSymbol())).booleanValue();
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean A2() {
        return ((Boolean) this.isForwardable.getValue()).booleanValue();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        if (getIsHint()) {
            return p();
        }
        String strP = p();
        return StringsKt__StringsKt.z0(strP) ? super.B() : strP;
    }

    public final boolean C2() {
        return ((Boolean) this.isKakaoVerified.getValue()).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
    public final String E2() {
        List<b.e> listC;
        String strJ;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            oM.e eVarY2 = y2();
            if (eVarY2 != null && (listC = eVarY2.c()) != null) {
                StringBuilder sb = new StringBuilder();
                for (b.e eVar : listC) {
                    if (eVar.k() != b.g.BUTTON && (strJ = eVar.j()) != null && !StringsKt__StringsKt.z0(strJ)) {
                        sb.append(strJ);
                        sb.append("\n");
                    }
                }
                if (sb.length() > 0) {
                    String string = sb.toString();
                    Intrinsics.i(string, "toString(...)");
                    int length = string.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.l(string.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    objectRef.C = string.subSequence(i, length + 1).toString();
                }
            }
        } catch (KakaoLinkSpec.KakaoLinkParseException unused) {
        }
        return (String) objectRef.C;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String M0() {
        return z2();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean Q1(EnumC2843a chatRoomType) {
        return C2();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String i1() {
        JSONObject jSONObject = get_attachmentJson();
        String strOptString = jSONObject != null ? jSONObject.optString("ka") : null;
        return strOptString == null ? "" : strOptString;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String p() {
        String string;
        String message = getMessage();
        if (message == null || StringsKt__StringsKt.z0(message)) {
            try {
                l2(oM.c.a.i(y2(), getMessage()));
            } catch (KakaoLinkSpec.KakaoLinkParseException unused) {
            }
        }
        String message2 = getMessage();
        if (message2 != null) {
            int length = message2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.l(message2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = message2.subSequence(i, length + 1).toString();
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
    public final boolean x2() {
        List listC;
        try {
            oM.e eVarY2 = y2();
            if (eVarY2 != null && (listC = eVarY2.c()) != null) {
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    if (((b.e) it.next()).k() == b.g.UNKNOWN) {
                        return true;
                    }
                }
            }
            return false;
        } catch (KakaoLinkSpec.KakaoLinkParseException unused) {
            return true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
    public final oM.e y2() throws KakaoLinkSpec.KakaoLinkParseException {
        JSONObject jSONObject;
        if (this.kakaoLinkAttachment == null) {
            String attachment = getAttachment();
            if (attachment != null) {
                try {
                    if (attachment.length() == 0) {
                        jSONObject = new JSONObject();
                        this.kakaoLinkAttachment = oM.c.a.e(getMessage(), f(), jSONObject);
                        l2(null);
                    } else {
                        jSONObject = new JSONObject(attachment);
                        this.kakaoLinkAttachment = oM.c.a.e(getMessage(), f(), jSONObject);
                        l2(null);
                    }
                } catch (Exception unused) {
                    throw new KakaoLinkSpec.KakaoLinkParseException();
                }
            } else {
                jSONObject = new JSONObject();
                this.kakaoLinkAttachment = oM.c.a.e(getMessage(), f(), jSONObject);
                l2(null);
            }
        }
        return this.kakaoLinkAttachment;
    }

    public final String z2() {
        String str = this.textMessage;
        if (str == null || StringsKt__StringsKt.z0(str)) {
            String strE2 = E2();
            this.textMessage = strE2;
            if (strE2 == null || StringsKt__StringsKt.z0(strE2)) {
                this.textMessage = App.I.a().getString(2132020275);
            }
        }
        String str2 = this.textMessage;
        Intrinsics.g(str2);
        int length = str2.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.l(str2.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str2.subSequence(i, length + 1).toString();
    }
}
