/**
 * Abstract - Keraksiz detallarni yashirish. Misol qilib aytganda oddiy funktsiya va
 * classda tana bor bo`lsa abstract fun/class da unday bo`lmaydi
 * subclass(boshqa class) da abstraction class funktsiya foydalanilsa uning ichidagi abstract funktsiyani
 * ovveride qilish kerak bo`ladi
 */

/**
 * Interface - bu nima qilish kerakligini rejalashtiruvchi funktatsya class sifatida ishlatiladi
 * interface ichida funktsiyalar yozilib meros oladigan klass da ovveride qilinish kerak bo`ladi
 */
/**
 * Abstract va Interfacening farqi shundaki
 * Abstract - Constructor bo`ladi, State variable saqlashi mumkin 1 ta meros
 * Interface - Constructor bo`lmaydi, Asosan method shartlari va bir nechta interface implemenent
 *
 * Qachon abstract ishlatamiz?
 * -> Umumiy logic bo`lsa
 *
 * Qachon interface ishlatamiz?
 * -> Capability xususiyat berish kerak bo`lsa
 * Masalan: Clickable, Draggable, Serializable
 */
fun main() {
    val clickPayment = ClickPayment()
    clickPayment.pay(10000)

    val bussines = Bussines()
    bussines.open()
    bussines.close()
}

// abstraction class ga misol
class ClickPayment:Payment(){
    override fun pay(amount: Int) {
        println("pay amount $amount")
    }
    // abstraction class dan object olib bo`lmaydi undan faqar meros olish mumkin
}

// intrafe ga misol
class Bussines:Planing{
    override fun open() {
        println("Opened...")
    }

    override fun close() {
       println("Closed...")
    }
}