package cs;

import Ry0.b;
import com.kakao.talk.log.noncrash.EmoticonNonCrashException;
import com.kakao.talk.module.emoticon.data.AltText;
import com.kakao.talk.util.DataBaseResourceCrypto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: cs.v, reason: from toString */
/* JADX INFO: compiled from: ItemResourceEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000e\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001!B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e*\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b(\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b!\u0010*R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b+\u0010\u0013¨\u0006,"}, d2 = {"Lcs/v;", "", "", "id", "", "itemCategory", "", "itemCode", "enc", "v", "<init>", "(Ljava/lang/Long;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "LHM/w;", "h", "()LHM/w;", "Lorg/json/JSONObject;", "i", "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "jsv", "f", "(Lorg/json/JSONObject;)Ljava/lang/String;", "key", "", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "I", "d", "Ljava/lang/String;", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ItemResourceEntity {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int itemCategory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String itemCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer enc;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String v;

    /* JADX INFO: renamed from: cs.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ItemResourceEntity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcs/v$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lcs/v;", "a", "(Lorg/json/JSONObject;)Lcs/v;", "", "TABLE_NAME", "Ljava/lang/String;", "COL_ITEM_CATEGORY", "COL_ITEM_ID", "COL_JS_RESOURCE_ID", "COL_JS_NAME", "COL_JS_THUMBNAIL", "COL_JS_SOUND", "COL_JS_SCON", "COL_JS_NAME2", "COL_JS_WIDTH", "COL_JS_HEIGHT", "COL_JS_TEXT", "COL_JS_XCON_VERSION", "COL_JS_KIDS", "COL_ENC", "COL_V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItemResourceEntity a(JSONObject jsonObject) {
            Object objB;
            Intrinsics.j(jsonObject, "jsonObject");
            try {
                Result.Companion companion = Result.D;
                HM.s sVarC = HM.s.Companion.c(jsonObject.getInt("item_category"));
                String string = jsonObject.getString("item_id");
                int iOptInt = jsonObject.optInt("enc");
                String string2 = jsonObject.getString("v");
                int iValue = sVarC.value();
                Intrinsics.g(string);
                objB = Result.b(new ItemResourceEntity(null, iValue, string, Integer.valueOf(iOptInt), string2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (Result.g(objB)) {
                objB = null;
            }
            return (ItemResourceEntity) objB;
        }

        public Companion() {
        }
    }

    public ItemResourceEntity(Long l, int i, String str, Integer num, String str2) {
        Intrinsics.j(str, "itemCode");
        this.id = l;
        this.itemCategory = i;
        this.itemCode = str;
        this.enc = num;
        this.v = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getEnc() {
        return this.enc;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    public final List<Integer> c(JSONObject jSONObject, String str) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONArray(jSONObject.getString(str));
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(Integer.valueOf(jSONArray.getInt(i)));
            }
            objB = Result.b(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (List) objB;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getItemCategory() {
        return this.itemCategory;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getItemCode() {
        return this.itemCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemResourceEntity)) {
            return false;
        }
        ItemResourceEntity itemResourceEntity = (ItemResourceEntity) other;
        return Intrinsics.e(this.id, itemResourceEntity.id) && this.itemCategory == itemResourceEntity.itemCategory && Intrinsics.e(this.itemCode, itemResourceEntity.itemCode) && Intrinsics.e(this.enc, itemResourceEntity.enc) && Intrinsics.e(this.v, itemResourceEntity.v);
    }

    public final String f(JSONObject jsv) throws JSONException {
        if (!jsv.has("sound")) {
            return null;
        }
        FM.f itemManager = yM.t.C().getItemManager();
        String str = this.itemCode;
        String string = jsv.getString("sound");
        Intrinsics.i(string, "getString(...)");
        return itemManager.b(str, string);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getV() {
        return this.v;
    }

    public final HM.w h() {
        long j;
        long userId;
        Object objB;
        Object objB2;
        String str;
        AltText altText;
        String strB;
        Integer num = this.enc;
        String str2 = this.v;
        if (num == null || str2 == null) {
            return null;
        }
        int iIntValue = num.intValue();
        try {
            Result.Companion companion = Result.D;
            try {
                Integer num2 = this.enc;
                if (num2 != null && num2.intValue() == 0) {
                    strB = str2;
                    userId = 0;
                    j = 0;
                } else {
                    userId = C0989d.a(Kp.b.a).getUserId();
                    j = 0;
                    try {
                        strB = DataBaseResourceCrypto.a.b(userId, iIntValue).b(str2);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Result.Companion companion2 = Result.D;
                            objB2 = Result.b(ResultKt.a(th));
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion3 = Result.D;
                            objB = Result.b(ResultKt.a(th));
                        }
                    }
                }
                objB2 = Result.b(new JSONObject(strB));
            } catch (Throwable th3) {
                th = th3;
                j = 0;
                userId = 0;
            }
            Throwable thE = Result.e(objB2);
            if (thE != null) {
                if (!StringsKt__StringsKt.o1(str2, '{', false, 2, (Object) null) || !StringsKt__StringsKt.k0(str2, '}', false, 2, (Object) null)) {
                    throw thE;
                }
                objB2 = new JSONObject(str2);
            }
            JSONObject jSONObject = (JSONObject) objB2;
            int i = jSONObject.getInt("resource_id");
            FM.f itemManager = yM.t.C().getItemManager();
            String str3 = this.itemCode;
            String string = jSONObject.getString("name");
            Intrinsics.i(string, "getString(...)");
            String strB2 = itemManager.b(str3, string);
            String str4 = this.itemCode;
            if (jSONObject.has("thumbnail")) {
                FM.f itemManager2 = yM.t.C().getItemManager();
                String str5 = this.itemCode;
                String string2 = jSONObject.getString("thumbnail");
                Intrinsics.i(string2, "getString(...)");
                str = itemManager2.b(str5, string2);
            } else {
                str = new String();
            }
            String str6 = str;
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (jSONObject.has("text")) {
                b.a aVar = Ry0.b.d;
                String strOptString = jSONObject.optString("text");
                Intrinsics.i(strOptString, "optString(...)");
                aVar.a();
                AltText altText2 = (AltText) aVar.c(AltText.Companion.serializer(), strOptString);
                altText = new AltText(altText2.a(), altText2.c(), altText2.b());
            } else {
                altText = new AltText((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
            }
            objB = Result.b(yM.t.C().getItemManager().c(HM.s.Companion.c(this.itemCategory), new HM.c(str4, i, strB2, str6, iOptInt, iOptInt2, altText, c(jSONObject, "kids")), f(jSONObject), jSONObject.has("name2") ? jSONObject.getString("name2") : null, jSONObject.has("scon") ? jSONObject.getString("scon") : null, jSONObject.has("xcon_version") ? Integer.valueOf(jSONObject.getInt("xcon_version")) : null));
        } catch (Throwable th4) {
            th = th4;
            j = 0;
            userId = 0;
        }
        Throwable thE2 = Result.e(objB);
        if (thE2 != null && userId > j && Random.C.n() % 1000 == 0) {
            InterfaceC1569i.a.a(C1560c.a.j(), new EmoticonNonCrashException("ItemResourceEntity decrypt failuserId: " + userId + " enc: " + iIntValue + " v: " + str2 + " itemCode: " + this.itemCode + "\nerrMsg:" + thE2.getMessage()), null, 2, null);
        }
        return (HM.w) (Result.g(objB) ? null : objB);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (((((l == null ? 0 : l.hashCode()) * 31) + Integer.hashCode(this.itemCategory)) * 31) + this.itemCode.hashCode()) * 31;
        Integer num = this.enc;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.v;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final JSONObject i() throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("item_category", this.itemCategory);
        jSONObject.put("item_id", this.itemCode);
        jSONObject.put("enc", this.enc);
        jSONObject.put("v", this.v);
        return jSONObject;
    }

    public String toString() {
        return "ItemResourceEntity(id=" + this.id + ", itemCategory=" + this.itemCategory + ", itemCode=" + this.itemCode + ", enc=" + this.enc + ", v=" + this.v + ")";
    }
}
