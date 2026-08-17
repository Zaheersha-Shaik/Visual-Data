package project.vizualdata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pieChart = findViewById<PieChart>(R.id.pieChart)

        val json = assets.open("expenses.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonArray = JSONArray(json)
        val entries = ArrayList<PieEntry>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            entries.add(
                PieEntry(
                    obj.getInt("amount").toFloat(),
                    obj.getString("category")
                )
            )
        }

        val dataSet = PieDataSet(entries, "Monthly Expenses")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()

        val data = PieData(dataSet)
        pieChart.data = data
        pieChart.setUsePercentValues(true)
        pieChart.animateY(1000)
    }
}
