package hello.friend

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    //private lateinit var userRecyclerView: RecyclerView
    private lateinit var userList: ArrayList<UserData>
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userList = ArrayList()
        adapter = UserAdapter(this,userList)
    }

}
