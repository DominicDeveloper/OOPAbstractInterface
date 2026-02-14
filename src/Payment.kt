abstract class Payment {
    abstract fun pay(amount: Int)

    fun printReceipt(){
        println("To`lov amalga oshirildi")
    }
}