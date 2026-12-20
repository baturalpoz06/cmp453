# CMP453 · Grup 16 | Canlı demo

**Sunumdan önce** [proje ZIP’ini indir](https://github.com/baturalpoz06/cmp453/raw/refs/heads/main/cmp453-group16-submission2.zip), tamamını kısa ve yazılabilir bir klasöre çıkart. Windows’ta proje kökündeki **DEMO.cmd** dosyasına çift tıkla. Pencereyi büyüt. İlk provayı sunum bilgisayarında internet varken yap.

- JDK 21 veya üzeri gerekli. PowerShell’de `java -version` ve `javac -version` ile kontrol et.
- İlk açılışta uygulama derlenmemişse betik Maven ile testleri çalıştırır. Maven PATH’te yoksa 3.9.11 sürümünü Maven Central’dan indirir, SHA-512 değerini doğrular ve projenin `cmp453.classroom.dsl/out` klasörüne açar. Sistem ayarları değişmez.
- Hazır klasörü sunuma kadar koru. Sonraki açılışlarda derlenmiş uygulama ve kütüphaneler kullanılır. Sadece ZIP’i başka bilgisayara taşımak ilk kurulumu gerektirir.
- **Enter** ile ilerle. **Q + Enter** geçiş ekranında demoyu bitirir. Son soruda Enter varsayılan 28 °C’yi seçer. İki **[PASS]** satırı beklenir.
- Kesintisiz prova için proje kökünde PowerShell’den `.\DEMO.cmd --auto` çalıştır. Java, Ecore veya grammar değiştiyse önce `.\DEMO.cmd --rebuild` kullan.

## Altı dakikalık anlatım

Süreler prova önerisidir. Tırnak içindeki İngilizce cümleler sunum için hazırladığımız konuşma örnekleridir. Ekrandaki değerler her çalıştırmada uygulamadan gelir.

### 1 · Ecore ve Xtext · 0:00–0:50

**Göster** — `ClassroomModel` altındaki koleksiyonları ve `AutomationRule` içindeki `conditions[]` ile `actions[]` alanlarını işaret et. Üstteki Ecore adresi aşağıdaki Xtext `import` satırıyla aynı. `Classroom returns cls::Classroom` bağlantısını göster.

> We defined the classroom concepts in Ecore. Our Xtext grammar imports that same metamodel. Each classroom we write becomes an instance of the Classroom class.

Diyagramı ayrıca göstermek istersen Eclipse’te `cmp453.classroom/model/classroom.aird` → **Design → Entities in a Class Diagram → classroom** yolundan önceden aç.

### 2 · ENG-101 modeli · 0:50–1:40

**Göster** — [eng-101.twin](../cmp453.classroom.dsl/examples/eng-101.twin) içinde kapasite 120, üç sensör, üç kural ve 5 dakikalık adımlar var. [eng-101.json](../cmp453.classroom.dsl/examples/eng-101.json) başlangıç durumunu ve zamanla değişen ölçümleri verir. Başlangıçta ışık açık, klima kapalıdır.

> The DSL defines the room and its rules. The JSON file supplies the events. We simulate two hours in five-minute steps.

### 3 · Doğrulama · 1:40–2:50

**İlk ekran** — `check` geçerli modeli denetler. `export` gerçek XMI üretir. `validate-xmi` aynı modeli bu kez XMI üzerinden okur. `VALID` ve `capacity="120"` satırlarını göster.

**Enter’a bas** — İlk teslimin kasıtlı hatalı [eng-101-invalid.xmi](../cmp453.classroom/examples/eng-101-invalid.xmi) dosyası reddedilir. Beş hata beklenir. Özellikle DC-08 satırında ders 11:00’de başlıyor, 10:50’de bitiyor. Diğerleri DC-03 cihaz kimliği, DC-09 çakışma, DC-10 kapasite ve DC-15 simülasyon parametreleri. İlk **[PASS]** bu kontrolün geçtiğini bildirir.

> The valid model also passes after export. Now the validator catches five violations. For example, this class ends before it starts.

Canlı kontrolde projenin CLI doğrulayıcısı çalışır. Eclipse OCL ile yapılan bağımsız karşılaştırma [burada](../cmp453.classroom.dsl/evidence/eclipse-ocl-check.txt). İkinci teslimin 20 hatalı DSL örneği ayrı bir testtir.

### 4 · Canlı simülasyon · 2:50–4:30

| Saat | Ekranda işaret et | Neden |
|---|---|---|
| 09:00 | `EVENT` | 95 kişi geliyor. |
| 09:30 | `SetMode ENG-101.AC1 COOLING` | Sınıf dolu ve 27 °C, 26 °C eşiğini geçiyor. |
| 10:00 | `NOTIFY` | 110 kişi, 120 × 0,90 = 108 sınırını geçiyor. Kapasite henüz aşılmadı. |
| 10:30 | `TIMER` | Sınıf boşalıyor. Işık hemen kapanmıyor. |
| 10:40 | `TurnOff ENG-101.L1` | Sınıf kesintisiz 10 dakika boş kaldı. |

> Cooling starts at nine thirty. At ten, we get one warning because occupancy exceeds ninety percent. The lights turn off only after ten empty minutes.

**Sorulursa** — 11:00’de klima hâlâ soğutma modunda. Modelde sınıf boşalınca klimayı kapatan bir aksiyon yok. Simülatör fiziksel sıcaklık değişimini hesaplamıyor.

### 5 · Tek değişkenli deney · 4:30–6:00

**Önce tahmin sor** — “What happens if we raise the threshold to 28 degrees?” Enter’a bas. Betik modelin ayrı bir kopyasında yalnızca `temperature > 26` koşulunu `temperature > 28` yapar. Aynı JSON ile simülasyonu yeniden çalıştırır.

**Karşılaştır** — Her iki koşuda da TS1 değeri 27. İlkinde `AC1 ACTIVE/COOLING`, ikincide `AC1 INACTIVE/OFF`. Kapasite uyarısı ve ışık kapatma zamanı aynı kalır. İkinci **[PASS]** bu farkı doğrular.

> The sensor data stayed the same. We changed one rule, and only the cooling action disappeared.

Sınır değeri sorulursa demoyu tekrar açıp son soruda **27** yaz. Kural `>` kullandığından eşitlik de klimayı çalıştırmaz. Bu karşılaştırma grubun ek deneyidir.

## Hoca ek senaryo isterse

Proje kökünde PowerShell aç. İkinci sınıf örneğinde ısıtma ve ışıkların devreye girmesini göster.

```powershell
cd .\cmp453.classroom.dsl
.\twin.cmd check examples\campus.twin
.\twin.cmd simulate examples\campus.twin examples\campus-b204.json --log out\b204.log
Select-String -Path out\b204.log -Pattern 'ACTION |NOTIFY '
```

09:20’de gelen 130 kişilik ölçümün reddedilmesini göstermek için aynı klasörde çalıştır.

```powershell
.\twin.cmd simulate examples\eng-101.twin examples\eng-101-dc11.json --log out\dc11.log
Select-String -Path out\dc11.log -Pattern 'VIOLATION DC-11' | Select-Object -First 1
```

Hoca yeni veri verirse [JSON biçimini](../cmp453.classroom.dsl/README.md#scenario-format) ve sınıf kimliğini kontrol et. Uyumlu dosyayı `out\yeni.json` olarak kaydet. ENG-101 için `.\twin.cmd simulate examples\eng-101.twin out\yeni.json` çalıştır. Sınıf veya kurallar değişiyorsa uygun `.twin` dosyasını da seç ve önce `check` çalıştır.

## Kayıtlar ve sorun giderme

- Her koşu ayrı bir `cmp453.classroom.dsl/out/demo-…` klasörü oluşturur. XMI, değiştirilmiş DSL kopyası, iki koşunun logları ve JSON sonuçları burada kalır.
- `[STOP]` görürsen üstteki hatayı ve `cmp453.classroom.dsl/out/demo-build.txt` dosyasını kontrol et. İlk derlemede internet gerekir. İki proje klasörünü yan yana tut.
- Yeni JDK’larda Guice kaynaklı `sun.misc.Unsafe` uyarısı görülebilir. Sonuçları `VALID`, beklenen beş hata ve iki **[PASS]** satırından kontrol et.
- Canlı çalıştırma aksarsa [önceki ENG-101 kaydını](../cmp453.classroom.dsl/evidence/eng-101.log) açıp önceden alınmış çıktı olduğunu belirt.

**Ders kaynakları** — *Smart Classroom Twin – Project Requirements*, basılı s. 2–3, özellikle §7 Final Demonstration. *Domain Analysis Specification*, §9. Teknik ayrıntılar için [Grup 16 raporu](../submission2-docs/report.pdf).
