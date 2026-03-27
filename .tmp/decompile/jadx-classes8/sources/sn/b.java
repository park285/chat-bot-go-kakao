package sn;

import Qy0.Y0;
import Qy0.c0;
import Ry0.w;
import android.content.Context;
import android.content.res.Resources;
import com.kakao.talk.bubble.scrap.UniversalScrapElementData;
import com.kakao.talk.bubble.universal.data.dto.UniversalContentDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalElementDataDto;
import com.kakao.talk.bubble.universal.data.exception.InvalidUniversalDataException;
import com.kakao.talk.bubble.universal.data.exception.UniversalOperationException;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import com.kakao.talk.core.exception.NonCrashLogException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.json.JSONObject;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import v0.y;
import wn.UniversalContentData;
import wn.UniversalElementData;
import wn.UniversalLayoutData;
import wn.UniversalStyleData;
import wn.UniversalViewData;

/* JADX INFO: compiled from: UniversalViewDataManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u000f*\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u0013\u0010 \u001a\u00020\u000f*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u000f*\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u0016*\u00020\u000f2\n\u0010'\u001a\u00060%j\u0002`&H\u0002¢\u0006\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0014\u0010\u000e\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102¨\u00064"}, d2 = {"Lsn/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LL7/c;", "f", "(Landroid/content/Context;)LL7/c;", "Lorg/json/JSONObject;", "rootJson", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "j", "(Lorg/json/JSONObject;)Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "json", "Lwn/j;", "h", "(Lorg/json/JSONObject;)Lwn/j;", "Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;", "scrapData", "g", "(Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;)Lwn/j;", "", "c", "(Landroid/content/Context;)V", "", "e", "(Lorg/json/JSONObject;)Ljava/lang/String;", "d", "(Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;)Ljava/lang/String;", "k", "Lwn/d;", "l", "(Lwn/d;)Lwn/j;", "cid", "m", "(Lwn/d;Ljava/lang/String;)Lwn/j;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "b", "(Lwn/j;Ljava/lang/StringBuilder;)V", "LL7/c;", "yogaConfigInstance", "Ljava/lang/Object;", "Ljava/lang/Object;", "configLock", "LRy0/b;", "LRy0/b;", "Lv0/y;", "Lv0/y;", "viewDataCache", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static volatile L7.c yogaConfigInstance;
    public static final b a = new b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Object configLock = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Ry0.b json = w.b((Ry0.b) null, new Function1() { // from class: sn.a
        public final Object invoke(Object obj) {
            return b.i((Ry0.e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final y<String, UniversalViewData> viewDataCache = new y<>(100);
    public static final int f = 8;

    public static final Unit i(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.g(true);
        eVar.h(true);
        return Unit.a;
    }

    public final void b(UniversalViewData universalViewData, StringBuilder sb) {
        UniversalContentData contentData = universalViewData.getContentData();
        if (contentData != null ? Intrinsics.e(contentData.getSearch(), Boolean.TRUE) : false) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(contentData.getTxt());
        }
        List<UniversalViewData> listC = universalViewData.c();
        if (listC != null) {
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                a.b((UniversalViewData) it.next(), sb);
            }
        }
    }

    public final void c(Context context) {
        try {
            com.facebook.soloader.p.l(context.getApplicationContext(), false);
        } catch (Throwable th) {
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("UniversalViewLayout soloader init failed " + th.getMessage(), th), null, 2, null);
        }
    }

    public final String d(UniversalScrapElementData scrapData) {
        String tid = scrapData.getTid();
        Map<String, UniversalContentDataDto> mapA = scrapData.a();
        if (mapA == null) {
            return null;
        }
        Ry0.b bVar = json;
        bVar.a();
        String strB = bVar.b(new c0(Y0.a, UniversalContentDataDto.INSTANCE.serializer()), mapA);
        if (strB == null) {
            return null;
        }
        CRC32 crc32 = new CRC32();
        byte[] bytes = strB.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        crc32.update(bytes);
        return tid + "-" + crc32.getValue();
    }

    public final String e(JSONObject json2) {
        String string;
        String strOptString = json2.optString("TID", "");
        JSONObject jSONObjectOptJSONObject = json2.optJSONObject("C");
        if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.toString()) == null) {
            return null;
        }
        CRC32 crc32 = new CRC32();
        byte[] bytes = string.getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        crc32.update(bytes);
        return strOptString + "-" + crc32.getValue();
    }

    public final L7.c f(Context context) {
        L7.c cVarA;
        UniversalOperationException universalOperationException;
        Intrinsics.j(context, "context");
        L7.c cVar = yogaConfigInstance;
        if (cVar != null) {
            return cVar;
        }
        synchronized (configLock) {
            cVarA = yogaConfigInstance;
            if (cVarA == null) {
                b bVar = a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.i(applicationContext, "getApplicationContext(...)");
                bVar.c(applicationContext);
                try {
                    cVarA = L7.d.a();
                    cVarA.b(false);
                    cVarA.a(Resources.getSystem().getDisplayMetrics().density);
                    yogaConfigInstance = cVarA;
                } finally {
                }
            }
        }
        Intrinsics.i(cVarA, "synchronized(...)");
        return cVarA;
    }

    public final UniversalViewData g(UniversalScrapElementData scrapData) {
        if (scrapData == null) {
            return null;
        }
        try {
            String strD = d(scrapData);
            if (strD == null) {
                return null;
            }
            y<String, UniversalViewData> yVar = viewDataCache;
            UniversalViewData universalViewData = (UniversalViewData) yVar.get(strD);
            if (universalViewData != null) {
                return universalViewData;
            }
            UniversalViewData universalViewDataL = l(pn.a.a(scrapData));
            yVar.put(strD, universalViewDataL);
            return universalViewDataL;
        } catch (Exception unused) {
            return null;
        }
    }

    public final UniversalViewData h(JSONObject json2) {
        if (json2 != null && json2.length() != 0) {
            try {
                String strE = e(json2);
                if (strE == null) {
                    return null;
                }
                y<String, UniversalViewData> yVar = viewDataCache;
                UniversalViewData universalViewData = (UniversalViewData) yVar.get(strE);
                if (universalViewData != null) {
                    return universalViewData;
                }
                UniversalViewData universalViewDataK = k(json2);
                yVar.put(strE, universalViewDataK);
                return universalViewDataK;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final UniversalPublicData j(JSONObject rootJson) {
        if (rootJson != null && rootJson.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = rootJson.optJSONObject("P");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                Ry0.b bVar = json;
                String string = jSONObjectOptJSONObject.toString();
                Intrinsics.i(string, "toString(...)");
                bVar.a();
                return (UniversalPublicData) bVar.c(UniversalPublicData.INSTANCE.serializer(), string);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final UniversalViewData k(JSONObject jSONObject) {
        try {
            Ry0.b bVar = json;
            String string = jSONObject.toString();
            Intrinsics.i(string, "toString(...)");
            bVar.a();
            return l(vn.b.a((UniversalElementDataDto) bVar.c(UniversalElementDataDto.INSTANCE.serializer(), string)));
        } catch (Exception unused) {
            throw new InvalidUniversalDataException();
        }
    }

    public final UniversalViewData l(UniversalElementData universalElementData) {
        UniversalViewData universalViewDataM = m(universalElementData, universalElementData.getLayoutData().getId());
        StringBuilder sb = new StringBuilder();
        b(universalViewDataM, sb);
        return UniversalViewData.b(universalViewDataM, null, null, null, null, null, sb.toString(), 31, null);
    }

    public final UniversalViewData m(UniversalElementData universalElementData, String str) {
        ArrayList arrayList;
        String id = universalElementData.getLayoutData().getId();
        String str2 = id == null ? str : id;
        UniversalContentData universalContentDataB = wn.c.b(id != null ? universalElementData.a().get(id) : null, universalElementData.getLayoutData().getValue());
        UniversalStyleData universalStyleDataA = wn.h.a(universalElementData.getLayoutData().getStyle(), universalContentDataB != null ? universalContentDataB.getStyle() : null);
        String tid = universalElementData.getTid();
        UniversalLayoutData universalLayoutDataB = UniversalLayoutData.b(universalElementData.getLayoutData(), null, null, null, universalStyleDataA, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -9, 15, null);
        List<UniversalLayoutData> listI = universalElementData.getLayoutData().i();
        if (listI != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listI) {
                UniversalLayoutData universalLayoutData = (UniversalLayoutData) obj;
                String id2 = universalLayoutData.getId();
                if (id2 == null || wn.c.b(universalElementData.a().get(id2), universalLayoutData.getValue()) != null) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(a.m(new UniversalElementData(universalElementData.getTid(), (UniversalLayoutData) it.next(), universalElementData.a()), str2));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        return new UniversalViewData(tid, universalLayoutDataB, universalContentDataB, arrayList, str2, null, 32, null);
    }
}
